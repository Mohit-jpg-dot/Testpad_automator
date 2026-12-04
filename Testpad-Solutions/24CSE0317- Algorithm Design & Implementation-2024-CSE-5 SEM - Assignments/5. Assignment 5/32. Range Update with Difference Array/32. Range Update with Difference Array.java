class Solution {
    public long[] applyUpdates(int n, int[][] ops) {
        long[] diff = new long[n + 1];
        for (int[] op : ops) {
            int l = op[0];
            int r = op[1];
            long x = op[2];
            diff[l] += x;
            if (r + 1 < n) {
                diff[r + 1] -= x;
            }
        }
        long[] res = new long[n];
        long current = 0;
        for (int i = 0; i < n; i++) {
            current += diff[i];
            res[i] = current;
        }
        return res;
    }
}