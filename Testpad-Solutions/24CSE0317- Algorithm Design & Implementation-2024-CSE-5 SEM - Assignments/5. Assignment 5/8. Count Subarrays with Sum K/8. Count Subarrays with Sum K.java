class Solution {
    public long countSubarrays(int[] arr, int k) {
        java.util.HashMap<Long, Integer> prefixSumCount = new java.util.HashMap<>();
        long currentSum = 0;
        long count = 0;
        prefixSumCount.put(0L, 1);
        for (int num : arr) {
            currentSum += num;
            long target = currentSum - k;
            if (prefixSumCount.containsKey(target)) {
                count += prefixSumCount.get(target);
            }
            prefixSumCount.put(currentSum, prefixSumCount.getOrDefault(currentSum, 0) + 1);
        }
        return count;
    }
}