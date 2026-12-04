class Solution {
    public boolean isValidSudoku(int[][] grid) {
        for (int i = 0; i < 3; i++) {
            boolean[] rowCheck = new boolean[4];
            boolean[] colCheck = new boolean[4];
            for (int j = 0; j < 3; j++) {
                int rVal = grid[i][j];
                int cVal = grid[j][i];
                if (rVal < 1 || rVal > 3 || rowCheck[rVal]) return false;
                rowCheck[rVal] = true;
                if (cVal < 1 || cVal > 3 || colCheck[cVal]) return false;
                colCheck[cVal] = true;
            }
        }
        return true;
    }
}