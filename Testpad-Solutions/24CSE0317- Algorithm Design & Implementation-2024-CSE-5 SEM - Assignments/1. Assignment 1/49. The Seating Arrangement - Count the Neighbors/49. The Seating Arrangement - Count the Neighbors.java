class Solution {
    public int[][] countNeighbors(int[][] matrix) {
        int m = matrix.length;
        int n = matrix[0].length;
        int[][] result = new int[m][n];
        int[] dr = {-1, 1, 0, 0};
        int[] dc = {0, 0, -1, 1};
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                int count = 0;
                for (int d = 0; d < 4; d++) {
                    int ni = i + dr[d];
                    int nj = j + dc[d];
                    if (ni >= 0 && ni < m && nj >= 0 && nj < n) {
                        if (matrix[ni][nj] == 1) {
                            count++;
                        }
                    }
                }
                result[i][j] = count;
            }
        }
        return result;
    }
}