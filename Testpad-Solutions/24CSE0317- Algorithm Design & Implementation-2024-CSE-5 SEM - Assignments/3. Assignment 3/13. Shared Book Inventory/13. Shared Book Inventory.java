class Solution {
    public int[] commonISBNs(int[] isbn1, int[] isbn2) {
        java.util.HashSet<Integer> set1 = new java.util.HashSet<>();
        for (int num : isbn1) {
            set1.add(num);
        }
        java.util.TreeSet<Integer> common = new java.util.TreeSet<>();
        for (int num : isbn2) {
            if (set1.contains(num)) {
                common.add(num);
            }
        }
        int[] result = new int[common.size()];
        int i = 0;
        for (int num : common) {
            result[i++] = num;
        }
        return result;
    }
}