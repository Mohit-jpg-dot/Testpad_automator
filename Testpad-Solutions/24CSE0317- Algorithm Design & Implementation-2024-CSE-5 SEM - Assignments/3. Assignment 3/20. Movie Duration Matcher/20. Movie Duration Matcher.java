class Solution {
    public int moviePairExists(int[] durations, int target) {
        java.util.HashSet<Integer> seen = new java.util.HashSet<>();
        for (int d : durations) {
            int complement = target - d;
            if (seen.contains(complement)) {
                return 1;
            }
            seen.add(d);
        }
        return 0;
    }
}