class Solution {
    public long[] rangeSum(int[] arr, int[][] queries) {
        int n = arr.length;
        long[] prefix = new long[n + 1];
        for (int i = 0; i < n; i++) {
            prefix[i + 1] = prefix[i] + arr[i];
        }
        long[] result = new long[queries.length];
        for (int i = 0; i < queries.length; i++) {
            int L = queries[i][0];
            int R = queries[i][1];
            result[i] = prefix[R + 1] - prefix[L];
        }
        return result;
    }
}