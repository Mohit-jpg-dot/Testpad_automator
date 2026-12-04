class Solution {
    public int getMaxGoldRow(int[][] grid) {
        int maxRowIndex = 0;
        long maxSum = Long.MIN_VALUE;
        for (int i = 0; i < grid.length; i++) {
            long currentSum = 0;
            for (int j = 0; j < grid[i].length; j++) {
                currentSum += grid[i][j];
            }
            if (currentSum > maxSum) {
                maxSum = currentSum;
                maxRowIndex = i;
            }
        }
        return maxRowIndex;
    }
}