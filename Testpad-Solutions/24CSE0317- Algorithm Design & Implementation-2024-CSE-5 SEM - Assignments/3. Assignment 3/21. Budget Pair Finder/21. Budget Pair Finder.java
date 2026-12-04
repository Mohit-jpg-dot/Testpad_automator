class Solution {
    public int budgetPairExists(int[] expenses, int budget) {
        java.util.HashSet<Integer> seen = new java.util.HashSet<>();
        for (int x : expenses) {
            int complement = budget - x;
            if (seen.contains(complement)) {
                return 1;
            }
            seen.add(x);
        }
        return 0;
    }
}