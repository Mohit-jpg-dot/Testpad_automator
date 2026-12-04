class Solution {
    public java.util.ArrayList<java.util.ArrayList<Integer>> buildAdjacencyList(int n, int[][] edges) {
        java.util.ArrayList<java.util.ArrayList<Integer>> adj = new java.util.ArrayList<>();
        for (int i = 0; i < n; i++) {
            adj.add(new java.util.ArrayList<Integer>());
        }
        for (int[] edge : edges) {
            int u = edge[0];
            int v = edge[1];
            adj.get(u).add(v);
            adj.get(v).add(u);
        }
        for (int i = 0; i < n; i++) {
            java.util.Collections.sort(adj.get(i));
        }
        return adj;
    }
}