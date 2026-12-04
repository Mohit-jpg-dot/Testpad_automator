class Solution {
    public void cleanDebrisRows(int[][] grid) {
        if (grid == null || grid.length == 0 || grid[0].length == 0) {
            return;
        }
        int m = grid.length;
        int n = grid[0].length;
        for (int i = 0; i < m; i++) {
            boolean allOnes = true;
            for (int j = 0; j < n; j++) {
                if (grid[i][j] != 1) {
                    allOnes = false;
                    break;
                }
            }
            if (allOnes) {
                for (int j = 0; j < n; j++) {
                    grid[i][j] = 0;
                }
            }
        }
    }
}