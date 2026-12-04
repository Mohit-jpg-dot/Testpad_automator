class Solution {
    public int shortestPath(int n, java.util.ArrayList<java.util.ArrayList<Integer>> adj, int source, int destination) {
        if (source == destination) {
            return 0;
        }
        boolean[] visited = new boolean[n];
        java.util.Queue<Integer> queue = new java.util.LinkedList<>();
        java.util.Queue<Integer> distance = new java.util.LinkedList<>();
        queue.add(source);
        distance.add(0);
        visited[source] = true;
        while (!queue.isEmpty()) {
            int curr = queue.poll();
            int dist = distance.poll();
            if (curr == destination) {
                return dist;
            }
            for (int neighbor : adj.get(curr)) {
                if (!visited[neighbor]) {
                    visited[neighbor] = true;
                    queue.add(neighbor);
                    distance.add(dist + 1);
                }
            }
        }
        return -1;
    }
}