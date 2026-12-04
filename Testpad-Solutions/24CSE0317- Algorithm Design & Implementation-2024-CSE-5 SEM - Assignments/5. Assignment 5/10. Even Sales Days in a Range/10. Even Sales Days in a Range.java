class Solution {
    public int minEvenDays(int[] sales, int[][] queries) {
        int n = sales.length;
        int[] prefix = new int[n + 1];
        for (int i = 0; i < n; i++) {
            prefix[i + 1] = prefix[i] + (sales[i] % 2 == 0 ? 1 : 0);
        }
        int minCount = Integer.MAX_VALUE;
        for (int[] q : queries) {
            int l = q[0];
            int r = q[1];
            int count = prefix[r + 1] - prefix[l];
            if (count < minCount) {
                minCount = count;
            }
        }
        return minCount;
    }
}