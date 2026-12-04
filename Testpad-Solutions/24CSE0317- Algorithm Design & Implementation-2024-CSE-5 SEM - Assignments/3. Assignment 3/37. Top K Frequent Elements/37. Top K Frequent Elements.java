class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        java.util.Map<Integer, Integer> countMap = new java.util.HashMap<>();
        for (int num : nums) {
            countMap.put(num, countMap.getOrDefault(num, 0) + 1);
        }
        java.util.PriorityQueue<Integer> pq = new java.util.PriorityQueue<>(
            (a, b) -> {
                int freqCompare = Integer.compare(countMap.get(a), countMap.get(b));
                if (freqCompare != 0) return freqCompare;
                return Integer.compare(b, a); // Larger number polled first -> placed later in result
            }
        );
        for (int key : countMap.keySet()) {
            pq.add(key);
            if (pq.size() > k) {
                pq.poll();
            }
        }
        int[] result = new int[k];
        for (int i = k - 1; i >= 0; i--) {
            result[i] = pq.poll();
        }
        return result;
    }
}