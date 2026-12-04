class Solution {
    public int[] reverseQueue(int[] arr) {
        java.util.Stack<Integer> stack = new java.util.Stack<>();
        for (int i = 0; i < arr.length; i++) {
            stack.push(arr[i]);
        }
        int[] reversed = new int[arr.length];
        for (int i = 0; i < arr.length; i++) {
            reversed[i] = stack.pop();
        }
        return reversed;
    }
}