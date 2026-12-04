class Solution {
    public int coldestColumn(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        long minSum = Long.MAX_VALUE;
        int minCol = 0;
        for (int c = 0; c < n; c++) {
            long currentSum = 0;
            for (int r = 0; r < m; r++) {
                currentSum += grid[r][c];
            }
            if (currentSum < minSum) {
                minSum = currentSum;
                minCol = c;
            }
        }
        return minCol;
    }
}