class Solution {
    public int[] buildSetList(int[] arr) {
        java.util.Stack<Integer> stack1 = new java.util.Stack<>();
        java.util.Stack<Integer> stack2 = new java.util.Stack<>();
        for (int num : arr) {
            stack1.push(num);
        }
        while (!stack1.isEmpty()) {
            int current = stack1.pop();
            while (!stack2.isEmpty() && stack2.peek() > current) {
                stack1.push(stack2.pop());
            }
            if (stack2.isEmpty() || stack2.peek() != current) {
                stack2.push(current);
            }
        }
        int size = stack2.size();
        int[] result = new int[size];
        for (int i = 0; i < size; i++) {
            result[i] = stack2.pop();
        }
        return result;
    }
}