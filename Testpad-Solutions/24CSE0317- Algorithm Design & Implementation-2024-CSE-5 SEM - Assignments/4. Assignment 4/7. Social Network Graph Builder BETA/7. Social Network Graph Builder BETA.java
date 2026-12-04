class Solution {
    public int[][] buildAdjacencyMatrix(int n, int[][] edges) {
        int[][] adj = new int[n][n];
        for (int[] edge : edges) {
            int u = edge[0];
            int v = edge[1];
            adj[u][v] = 1;
            adj[v][u] = 1;
        }
        return adj;
    }
}