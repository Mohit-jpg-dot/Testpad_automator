class Solution {
    public int[] commonCourses(int[] courses1, int[] courses2) {
        java.util.HashSet<Integer> set1 = new java.util.HashSet<>();
        for (int c : courses1) {
            set1.add(c);
        }
        java.util.TreeSet<Integer> common = new java.util.TreeSet<>();
        for (int c : courses2) {
            if (set1.contains(c)) {
                common.add(c);
            }
        }
        int[] result = new int[common.size()];
        int i = 0;
        for (int c : common) {
            result[i++] = c;
        }
        return result;
    }
}