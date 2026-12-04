class Solution {
    public java.util.ArrayList<Integer> printShortestPath(int n, java.util.ArrayList<java.util.ArrayList<Integer>> adj, int source, int destination) {
        java.util.ArrayList<Integer> path = new java.util.ArrayList<>();
        if (source < 0 || source >= n || destination < 0 || destination >= n) {
            return path;
        }
        int[] parent = new int[n];
        java.util.Arrays.fill(parent, -1);
        boolean[] visited = new boolean[n];
        java.util.Queue<Integer> queue = new java.util.LinkedList<>();
        queue.add(source);
        visited[source] = true;
        boolean found = false;
        while (!queue.isEmpty()) {
            int curr = queue.poll();
            if (curr == destination) {
                found = true;
                break;
            }
            for (int neighbor : adj.get(curr)) {
                if (!visited[neighbor]) {
                    visited[neighbor] = true;
                    parent[neighbor] = curr;
                    queue.add(neighbor);
                }
            }
        }
        if (!found) {
            return path;
        }
        int curr = destination;
        while (curr != -1) {
            path.add(curr);
            curr = parent[curr];
        }
        java.util.Collections.reverse(path);
        return path;
    }
}