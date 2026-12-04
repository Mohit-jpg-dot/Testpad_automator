class Solution {
    public java.util.ArrayList<Integer> dfsTraversal(int n, java.util.ArrayList<java.util.ArrayList<Integer>> adj, int source) {
        java.util.ArrayList<Integer> result = new java.util.ArrayList<>();
        boolean[] visited = new boolean[n];
        dfs(source, adj, visited, result);
        return result;
    }
    private void dfs(int u, java.util.ArrayList<java.util.ArrayList<Integer>> adj, boolean[] visited, java.util.ArrayList<Integer> result) {
        visited[u] = true;
        result.add(u);
        for (int v : adj.get(u)) {
            if (!visited[v]) {
                dfs(v, adj, visited, result);
            }
        }
    }
}