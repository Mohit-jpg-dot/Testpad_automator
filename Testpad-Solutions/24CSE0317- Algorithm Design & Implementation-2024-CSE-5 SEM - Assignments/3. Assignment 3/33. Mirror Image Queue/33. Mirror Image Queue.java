class Solution {
    public String[] mirrorQueue(String[] arr) {
        int n = arr.length;
        String[] result = new String[2 * n];
        for (int i = 0; i < n; i++) {
            result[i] = arr[i];
            result[2 * n - 1 - i] = arr[i];
        }
        return result;
    }
}