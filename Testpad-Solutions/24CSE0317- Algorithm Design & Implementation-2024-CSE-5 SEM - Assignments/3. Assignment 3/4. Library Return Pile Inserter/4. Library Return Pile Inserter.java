class Solution {
    public int[] insertIntoSorted(int[] stack, int id) {
        java.util.Stack<Integer> mainStack = new java.util.Stack<>();
        java.util.Stack<Integer> tempStack = new java.util.Stack<>();
        for (int i = stack.length - 1; i >= 0; i--) {
            mainStack.push(stack[i]);
        }
        while (!mainStack.isEmpty() && mainStack.peek() < id) {
            tempStack.push(mainStack.pop());
        }
        mainStack.push(id);
        while (!tempStack.isEmpty()) {
            mainStack.push(tempStack.pop());
        }
        int[] result = new int[stack.length + 1];
        for (int i = 0; i < result.length; i++) {
            result[i] = mainStack.pop();
        }
        return result;
    }
}