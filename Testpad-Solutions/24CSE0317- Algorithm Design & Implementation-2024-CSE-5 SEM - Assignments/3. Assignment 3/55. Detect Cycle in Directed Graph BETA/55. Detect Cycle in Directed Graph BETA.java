class Solution {
    public int hasCycle(int n, java.util.ArrayList<java.util.ArrayList<Integer>> adj) {
        int[] visited = new int[n]; // 0: unvisited, 1: visiting, 2: visited
        for (int i = 0; i < n; i++) {
            if (visited[i] == 0) {
                if (dfs(i, adj, visited)) {
                    return 1;
                }
            }
        }
        return 0;
    }
    private boolean dfs(int u, java.util.ArrayList<java.util.ArrayList<Integer>> adj, int[] visited) {
        visited[u] = 1;
        for (int v : adj.get(u)) {
            if (visited[v] == 1) {
                return true;
            }
            if (visited[v] == 0) {
                if (dfs(v, adj, visited)) {
                    return true;
                }
            }
        }
        visited[u] = 2;
        return false;
    }
}