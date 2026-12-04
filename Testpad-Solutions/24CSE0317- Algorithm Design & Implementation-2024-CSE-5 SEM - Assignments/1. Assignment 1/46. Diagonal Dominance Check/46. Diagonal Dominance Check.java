class Solution {
    public boolean isDiagonalDominant(int[][] mat) {
        int n = mat.length;
        int mainSum = 0;
        int antiSum = 0;
        for (int i = 0; i < n; i++) {
            mainSum += mat[i][i];
            antiSum += mat[i][n - 1 - i];
        }
        return mainSum > antiSum;
    }
}