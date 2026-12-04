class Solution {
    public int hasNegativeCycle(int n, int[][] edges) {
        long[] dist = new long[n];
        // Since the graph might be disconnected, initialize all vertices as reachable 
        // by setting their distance to 0, or add a virtual source. 
        // Bellman-Ford starting from dist[i] = 0 for all i allows detecting negative cycles in any component.
        for (int i = 0; i < n; i++) {
            dist[i] = 0;
        }
        // Relax edges n - 1 times
        for (int i = 0; i < n - 1; i++) {
            for (int[] edge : edges) {
                int u = edge[0];
                int v = edge[1];
                int w = edge[2];
                if (dist[u] + w < dist[v]) {
                    dist[v] = dist[u] + w;
                }
            }
        }
        // Check for negative cycle
        for (int[] edge : edges) {
            int u = edge[0];
            int v = edge[1];
            int w = edge[2];
            if (dist[u] + w < dist[v]) {
                return 1;
            }
        }
        return 0;
    }
}