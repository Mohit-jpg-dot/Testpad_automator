class Solution {
    public int evaluatePostfix(String exp) {
        java.util.Stack<Integer> stack = new java.util.Stack<>();
        for (int i = 0; i < exp.length(); i++) {
            char c = exp.charAt(i);
            if (Character.isDigit(c)) {
                stack.push(c - '0');
            } else {
                int val2 = stack.pop();
                int val1 = stack.pop();
                switch (c) {
                    case '+':
                        stack.push(val1 + val2);
                        break;
                    case '-':
                        stack.push(val1 - val2);
                        break;
                    case '*':
                        stack.push(val1 * val2);
                        break;
                    case '/':
                        stack.push(val1 / val2);
                        break;
                    case '^':
                        stack.push((int) Math.pow(val1, val2));
                        break;
                }
            }
        }
        return stack.pop();
    }
}