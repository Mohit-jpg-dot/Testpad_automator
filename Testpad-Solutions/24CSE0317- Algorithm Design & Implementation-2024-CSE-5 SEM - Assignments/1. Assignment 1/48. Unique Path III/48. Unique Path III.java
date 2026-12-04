class Solution {
    public static int uniquePathsIII(int[][] grid) {
        int startX = 0, startY = 0;
        int nonObstacles = 0;
        int m = grid.length;
        int n = grid[0].length;
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (grid[i][j] == 1) {
                    startX = i;
                    startY = j;
                    nonObstacles++;
                } else if (grid[i][j] == 0) {
                    nonObstacles++;
                }
            }
        }
        return dfs(grid, startX, startY, nonObstacles);
    }
    private static int dfs(int[][] grid, int r, int c, int left) {
        if (r < 0 || r >= grid.length || c < 0 || c >= grid[0].length || grid[r][c] == -1) {
            return 0;
        }
        if (grid[r][c] == 2) {
            return left == 0 ? 1 : 0;
        }
        int temp = grid[r][c];
        grid[r][c] = -1;
        left--;
        int paths = dfs(grid, r + 1, c, left) +
                    dfs(grid, r - 1, c, left) +
                    dfs(grid, r, c + 1, left) +
                    dfs(grid, r, c - 1, left);
        grid[r][c] = temp;
        return paths;
    }
}