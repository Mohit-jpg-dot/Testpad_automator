class Solution {
    public int[] countSmaller(int[] marks, int[] queries) {
        int[] result = new int[queries.length];
        for (int i = 0; i < queries.length; i++) {
            int x = queries[i];
            int low = 0, high = marks.length;
            while (low < high) {
                int mid = low + (high - low) / 2;
                if (marks[mid] < x) {
                    low = mid + 1;
                } else {
                    high = mid;
                }
            }
            result[i] = low;
        }
        return result;
    }
}