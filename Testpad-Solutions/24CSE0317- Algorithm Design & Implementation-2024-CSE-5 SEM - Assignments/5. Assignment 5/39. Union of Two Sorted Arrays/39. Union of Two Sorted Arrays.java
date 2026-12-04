class Solution {
    public int[] sortedUnion(int[] a, int[] b) {
        java.util.List<Integer> result = new java.util.ArrayList<>();
        int i = 0, j = 0;
        int n = a.length, m = b.length;
        while (i < n && j < m) {
            int val;
            if (a[i] < b[j]) {
                val = a[i];
                i++;
            } else if (a[i] > b[j]) {
                val = b[j];
                j++;
            } else {
                val = a[i];
                i++;
                j++;
            }
            if (result.isEmpty() || result.get(result.size() - 1) != val) {
                result.add(val);
            }
        }
        while (i < n) {
            int val = a[i++];
            if (result.isEmpty() || result.get(result.size() - 1) != val) {
                result.add(val);
            }
        }
        while (j < m) {
            int val = b[j++];
            if (result.isEmpty() || result.get(result.size() - 1) != val) {
                result.add(val);
            }
        }
        int[] unionArray = new int[result.size()];
        for (int k = 0; k < result.size(); k++) {
            unionArray[k] = result.get(k);
        }
        return unionArray;
    }
}