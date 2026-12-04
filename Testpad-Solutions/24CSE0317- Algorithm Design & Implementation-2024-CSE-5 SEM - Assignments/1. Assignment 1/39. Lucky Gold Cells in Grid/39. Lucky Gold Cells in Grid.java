class Solution {
    public int[] extractLuckyCells(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        int[] rowMax = new int[m];
        int[] colMin = new int[n];
        for (int i = 0; i < m; i++) {
            int max = grid[i][0];
            for (int j = 1; j < n; j++) {
                if (grid[i][j] > max) {
                    max = grid[i][j];
                }
            }
            rowMax[i] = max;
        }
        for (int j = 0; j < n; j++) {
            int min = grid[0][j];
            for (int i = 1; i < m; i++) {
                if (grid[i][j] < min) {
                    min = grid[i][j];
                }
            }
            colMin[j] = min;
        }
        java.util.ArrayList<Integer> lucky = new java.util.ArrayList<>();
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (grid[i][j] == rowMax[i] && grid[i][j] == colMin[j]) {
                    lucky.add(grid[i][j]);
                }
            }
        }
        int[] result = new int[lucky.size()];
        for (int i = 0; i < lucky.size(); i++) {
            result[i] = lucky.get(i);
        }
        return result;
    }
}