import re
import unicodedata
from pathlib import Path

from selenium.common.exceptions import StaleElementReferenceException, TimeoutException
from selenium.webdriver.common.by import By
from selenium.webdriver.support import expected_conditions as EC


CODE_EXTENSIONS = {".c", ".cpp", ".java", ".py", ".sql"}


def _xpath_literal(value: str) -> str:
    if "'" not in value:
        return f"'{value}'"
    if '"' not in value:
        return f'"{value}"'
    parts = value.split("'")
    return "concat(" + ', "\'", '.join(f"'{part}'" for part in parts) + ")"


def _visible_exact_text(driver, text: str):
    xpath = f"//*[normalize-space(.)={_xpath_literal(text)}]"
    return [
        element for element in driver.find_elements(By.XPATH, xpath)
        if element.is_displayed()
    ]


def _click_exact_text(driver, wait, text: str) -> None:
    element = wait.until(
        lambda current_driver: (
            _visible_exact_text(current_driver, text) or False
        )
    )
    driver.execute_script("arguments[0].click();", element[-1])


def _normalized_title(value: str) -> str:
    normalized = unicodedata.normalize("NFKD", value).casefold()
    return "".join(character for character in normalized if character.isalnum())


def _assignment_directories(assignments_root: Path) -> list[tuple[int, Path]]:
    directories = []
    for path in assignments_root.iterdir():
        match = re.fullmatch(r"(\d+)\.\s*Assignment\s+\d+", path.name)
        if path.is_dir() and match:
            directories.append((int(match.group(1)), path))
    return sorted(directories)


def _find_solution(
    assignment_directory: Path, question_number: str, question_name: str
) -> Path:
    expected_title = _normalized_title(question_name)
    matching_directories = [
        path
        for path in assignment_directory.iterdir()
        if path.is_dir()
        and re.match(rf"^{re.escape(question_number)}\.\s*", path.name)
        and _normalized_title(
            re.sub(rf"^{re.escape(question_number)}\.\s*", "", path.name)
        ) == expected_title
    ]
    if len(matching_directories) != 1:
        raise FileNotFoundError(
            f"Expected one solution folder for question "
            f"{question_number}. {question_name} in {assignment_directory}, "
            f"found {len(matching_directories)}"
        )

    code_files = sorted(
        path for path in matching_directories[0].iterdir()
        if path.is_file() and path.suffix.lower() in CODE_EXTENSIONS
    )
    if len(code_files) != 1:
        raise FileNotFoundError(
            f"Expected one code file in {matching_directories[0]}, "
            f"found {len(code_files)}"
        )
    return code_files[0]


def _question_details(question):
    question_number = question.find_element(
        By.CLASS_NAME, "course-question-number"
    ).text.strip()
    question_name = question.find_element(
        By.CLASS_NAME, "course-question-name"
    ).text.strip()
    question_type = question.find_element(
        By.CLASS_NAME, "course-question-type"
    ).text.strip()
    return question_number, question_name, question_type


def _assignment_question_keys(assignment_directory: Path) -> set[tuple[str, str]]:
    questions = set()
    for path in assignment_directory.iterdir():
        if not path.is_dir():
            continue
        match = re.match(r"^(\d+)\.\s*(.*)$", path.name)
        if match:
            question_number = str(int(match.group(1)))
            questions.add((question_number, _normalized_title(match.group(2))))
    return questions


def _visible_questions(driver):
    return [
        question for question in driver.find_elements(
            By.CLASS_NAME, "course-question"
        )
        if question.is_displayed()
    ]


def _select_assignment_card(driver, wait, assignment_label: str) -> None:
    def find_card(current_driver):
        for card in current_driver.find_elements(By.CLASS_NAME, "course-topics"):
            if not card.is_displayed():
                continue
            name = card.find_element(
                By.CSS_SELECTOR, ".course-topics-name > p"
            ).text.strip()
            if name == assignment_label:
                return card
        return False

    card = wait.until(find_card)
    if "clicked" in card.get_attribute("class").split():
        return

    driver.execute_script(
        "arguments[0].scrollIntoView({block: 'center'});", card
    )
    card.click()
    wait.until(
        lambda current_driver: (
            card := find_card(current_driver)
        )
        and "clicked" in card.get_attribute("class").split()
    )


def _assignment_questions_loaded(driver, expected_questions) -> bool:
    try:
        questions = _visible_questions(driver)
        if len(questions) != len(expected_questions):
            return False
        actual_questions = {
            (
                str(int(number)),
                _normalized_title(name),
            )
            for number, name, _ in (
                _question_details(question) for question in questions
            )
        }
        return actual_questions == expected_questions
    except StaleElementReferenceException:
        return False


def complete_assignments(
    driver,
    wait,
    assignments_root: Path,
    course_name: str,
    wait_for_loader_disappearance,
    complete_coding_question,
    retry_questions: set[tuple[int, int]] | None = None,
) -> None:
    assignments_root = Path(assignments_root).expanduser()
    if not assignments_root.is_dir():
        raise FileNotFoundError(
            f"Assignments folder does not exist: {assignments_root}"
        )

    assignments = _assignment_directories(assignments_root)
    if not assignments:
        raise FileNotFoundError(
            f"No numbered assignment folders found in {assignments_root}"
        )
    retry_questions = retry_questions or set()

    assignments_tab = _visible_exact_text(driver, "Assignments")
    if assignments_tab:
        driver.execute_script("arguments[0].click();", assignments_tab[-1])
    else:
        driver.back()
        wait_for_loader_disappearance()
        course_link = wait.until(
            EC.presence_of_element_located(
                (
                    By.XPATH,
                    f"//a[normalize-space(.)={_xpath_literal(course_name)}]",
                )
            )
        )
        course_card = course_link.find_element(By.XPATH, "../..")
        assignments_tab = course_card.find_element(
            By.CSS_SELECTOR,
            "[class='icons-link-container tooltip-up'][data-customtooltip='Assignments']",
        )
        driver.execute_script("arguments[0].click();", assignments_tab)
    wait_for_loader_disappearance()

    original_window = driver.current_window_handle
    submission_failures = []
    for assignment_number, assignment_directory in assignments:
        assignment_label = f"Assignment {assignment_number}"
        _select_assignment_card(driver, wait, assignment_label)
        wait_for_loader_disappearance()

        expected_questions = _assignment_question_keys(assignment_directory)
        if not expected_questions:
            raise ValueError(f"No numbered question folders in {assignment_directory}")
        try:
            wait.until(
                lambda current_driver: _assignment_questions_loaded(
                    current_driver, expected_questions
                )
            )
        except TimeoutException as error:
            raise TimeoutException(
                f"Questions did not load for {assignment_label}"
            ) from error

        questions = _visible_questions(driver)
        if not questions:
            raise ValueError(f"No questions found in {assignment_label}")

        question_details = [_question_details(question) for question in questions]
        print(
            f"{assignment_label}: {len(question_details)} questions "
            f"({assignment_directory.name})"
        )

        for question_number, question_name, question_type in question_details:
            question = next(
                (
                    candidate for candidate in driver.find_elements(
                        By.CLASS_NAME, "course-question"
                    )
                    if candidate.is_displayed()
                    and _question_details(candidate)[:2]
                    == (question_number, question_name)
                ),
                None,
            )
            if question is None:
                raise ValueError(
                    f"Could not find {assignment_label} question "
                    f"{question_number}. {question_name}"
                )
            is_completed = bool(
                question.find_elements(
                    By.CSS_SELECTOR, ".question-complete-tick-mark-mv > img"
                )
            )
            if is_completed and (
                assignment_number, int(question_number)
            ) not in retry_questions:
                print(
                    f"Skipping completed question {question_number}. "
                    f"{question_name}"
                )
                continue
            if question_type != "Coding":
                raise ValueError(
                    f"Unsupported assignment question type "
                    f"{question_type!r} for {question_name}"
                )

            solution_path = _find_solution(
                assignment_directory, question_number, question_name
            )
            print(f"Submitting {question_number}. {question_name}")

            question.find_element(
                By.CLASS_NAME, "isQuestionModal"
            ).click()
            wait.until(EC.number_of_windows_to_be(2))
            attempt_window = next(
                handle for handle in driver.window_handles
                if handle != original_window
            )
            driver.switch_to.window(attempt_window)
            try:
                wait_for_loader_disappearance()
                complete_coding_question(str(solution_path))
                print(f"Question submitted successfully: {question_name}")
            except (TimeoutException, ValueError) as error:
                message = str(error) or type(error).__name__
                submission_failures.append(
                    f"{assignment_label} question {question_number} "
                    f"({question_name}): {message}"
                )
                print(
                    f"Submission not confirmed for {question_name}; "
                    "continuing to the next question."
                )
            finally:
                if attempt_window in driver.window_handles:
                    driver.switch_to.window(attempt_window)
                    driver.close()
                driver.switch_to.window(original_window)
            wait_for_loader_disappearance()

    if submission_failures:
        raise RuntimeError(
            "Some assignment submissions were not confirmed:\n"
            + "\n".join(submission_failures)
        )
