class Solution {
    public int evaluatePrefix(String exp) {
        java.util.Stack<Integer> stack = new java.util.Stack<>();
        for (int i = exp.length() - 1; i >= 0; i--) {
            char c = exp.charAt(i);
            if (Character.isDigit(c)) {
                stack.push(c - '0');
            } else {
                int op1 = stack.pop();
                int op2 = stack.pop();
                int res = 0;
                switch (c) {
                    case '+':
                        res = op1 + op2;
                        break;
                    case '-':
                        res = op1 - op2;
                        break;
                    case '*':
                        res = op1 * op2;
                        break;
                    case '/':
                        res = op1 / op2;
                        break;
                    case '^':
                        res = (int) Math.pow(op1, op2);
                        break;
                }
                stack.push(res);
            }
        }
        return stack.pop();
    }
}