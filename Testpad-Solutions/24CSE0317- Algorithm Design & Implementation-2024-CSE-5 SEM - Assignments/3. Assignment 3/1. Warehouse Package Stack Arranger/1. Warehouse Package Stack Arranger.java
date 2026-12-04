import java.util.ArrayDeque;
import java.util.Deque;
class Solution {
    public int[] sortStack(int[] arr) {
        int n = arr.length;
        Deque<Integer> src = new ArrayDeque<>();
        Deque<Integer> tmp = new ArrayDeque<>();
        for (int i = n - 1; i >= 0; i--) {
            src.push(arr[i]);
        }
        while (!src.isEmpty()) {
            int curr = src.pop();
            while (!tmp.isEmpty() && tmp.peek() > curr) {
                src.push(tmp.pop());
            }
            tmp.push(curr);
        }
        // Fill from n - 1 down to 0 so the smallest element lands at index 0
        int[] sorted = new int[n];
        for (int i = n - 1; i >= 0; i--) {
            sorted[i] = tmp.pop();
        }
        return sorted;
    }
}