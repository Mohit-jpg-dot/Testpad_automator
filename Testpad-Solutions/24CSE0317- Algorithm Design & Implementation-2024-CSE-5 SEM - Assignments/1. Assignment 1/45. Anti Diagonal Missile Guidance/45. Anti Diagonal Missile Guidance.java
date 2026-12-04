class Solution {
    public int antiDiagonalSum(int[][] mat) {
        int sum = 0;
        int n = mat.length;
        for (int i = 0; i < n; i++) {
            sum += mat[i][n - 1 - i];
        }
        return sum;
    }
}