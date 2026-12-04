class Solution {
    public int countSubsequences(int[] nums) {
        java.util.Set<String> unique = new java.util.HashSet<>();
        backtrack(nums, 0, new java.util.ArrayList<>(), unique);
        return unique.size();
    }
    private void backtrack(int[] nums, int start, java.util.List<Integer> path, java.util.Set<String> unique) {
        if (path.size() >= 2) {
            unique.add(path.toString());
        }
        for (int i = start; i < nums.length; i++) {
            if (path.isEmpty() || nums[i] >= path.get(path.size() - 1)) {
                path.add(nums[i]);
                backtrack(nums, i + 1, path, unique);
                path.remove(path.size() - 1);
            }
        }
    }
}