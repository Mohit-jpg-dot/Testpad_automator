class Solution {
    public int[] intersection(int[] nums1, int[] nums2) {
        java.util.HashSet<Integer> set1 = new java.util.HashSet<>();
        for (int num : nums1) {
            set1.add(num);
        }
        java.util.HashSet<Integer> intersectionSet = new java.util.HashSet<>();
        for (int num : nums2) {
            if (set1.contains(num)) {
                intersectionSet.add(num);
            }
        }
        int[] result = new int[intersectionSet.size()];
        int i = 0;
        for (int num : intersectionSet) {
            result[i++] = num;
        }
        return result;
    }
}