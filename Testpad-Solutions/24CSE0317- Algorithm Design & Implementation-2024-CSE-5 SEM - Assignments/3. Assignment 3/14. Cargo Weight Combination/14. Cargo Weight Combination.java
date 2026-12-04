class Solution {
    public int cargoPairExists(int[] weights, int target) {
        java.util.HashSet<Long> seen = new java.util.HashSet<>();
        for (int w : weights) {
            long complement = (long) target - w;
            if (seen.contains(complement)) {
                return 1;
            }
            seen.add((long) w);
        }
        return 0;
    }
}