class Solution {
    public int[] mutualFriends(int[] list1, int[] list2) {
        java.util.HashSet<Integer> set1 = new java.util.HashSet<>();
        for (int id : list1) {
            set1.add(id);
        }
        java.util.HashSet<Integer> mutual = new java.util.HashSet<>();
        for (int id : list2) {
            if (set1.contains(id)) {
                mutual.add(id);
            }
        }
        int[] result = new int[mutual.size()];
        int idx = 0;
        for (int id : mutual) {
            result[idx++] = id;
        }
        java.util.Arrays.sort(result);
        return result;
    }
}