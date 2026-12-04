class Solution {
    public int minCost(int[] ropes) {
        java.util.PriorityQueue<Integer> pq = new java.util.PriorityQueue<>();
        for (int rope : ropes) {
            pq.add(rope);
        }
        int totalCost = 0;
        while (pq.size() > 1) {
            int first = pq.poll();
            int second = pq.poll();
            int cost = first + second;
            totalCost += cost;
            pq.add(cost);
        }
        return totalCost;
    }
}