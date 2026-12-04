class Solution {
    public java.util.ArrayList<Integer> bfsTraversal(int n, java.util.ArrayList<java.util.ArrayList<Integer>> adj, int source) {
        java.util.ArrayList<Integer> bfsOrder = new java.util.ArrayList<>();
        boolean[] visited = new boolean[n];
        java.util.Queue<Integer> queue = new java.util.LinkedList<>();
        visited[source] = true;
        queue.add(source);
        while (!queue.isEmpty()) {
            int current = queue.poll();
            bfsOrder.add(current);
            for (int neighbor : adj.get(current)) {
                if (!visited[neighbor]) {
                    visited[neighbor] = true;
                    queue.add(neighbor);
                }
            }
        }
        return bfsOrder;
    }
}