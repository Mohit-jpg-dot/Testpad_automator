class Solution {
    public int hasCycle(int n, java.util.ArrayList<java.util.ArrayList<Integer>> adj) {
        boolean[] visited = new boolean[n];
        for (int i = 0; i < n; i++) {
            if (!visited[i]) {
                if (dfs(i, -1, visited, adj)) {
                    return 1;
                }
            }
        }
        return 0;
    }
    private boolean dfs(int curr, int parent, boolean[] visited, java.util.ArrayList<java.util.ArrayList<Integer>> adj) {
        visited[curr] = true;
        for (int neighbor : adj.get(curr)) {
            if (!visited[neighbor]) {
                if (dfs(neighbor, curr, visited, adj)) {
                    return true;
                }
            } else if (neighbor != parent) {
                return true;
            }
        }
        return false;
    }
}