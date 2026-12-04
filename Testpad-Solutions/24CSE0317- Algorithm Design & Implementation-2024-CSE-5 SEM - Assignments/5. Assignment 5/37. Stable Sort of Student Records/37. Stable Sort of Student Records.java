class Solution {
    public String[] rankStudents(String[] names, int[] marks) {
        int n = names.length;
        Integer[] indices = new Integer[n];
        for (int i = 0; i < n; i++) {
            indices[i] = i;
        }
        Integer[] temp = new Integer[n];
        mergeSort(indices, temp, marks, 0, n - 1);
        String[] result = new String[n];
        for (int i = 0; i < n; i++) {
            result[i] = names[indices[i]];
        }
        return result;
    }
    private void mergeSort(Integer[] indices, Integer[] temp, int[] marks, int left, int right) {
        if (left >= right) {
            return;
        }
        int mid = left + (right - left) / 2;
        mergeSort(indices, temp, marks, left, mid);
        mergeSort(indices, temp, marks, mid + 1, right);
        merge(indices, temp, marks, left, mid, right);
    }
    private void merge(Integer[] indices, Integer[] temp, int[] marks, int left, int mid, int right) {
        for (int i = left; i <= right; i++) {
            temp[i] = indices[i];
        }
        int i = left;
        int j = mid + 1;
        int k = left;
        while (i <= mid && j <= right) {
            // Stable sort condition: if marks are equal, take from left half first
            if (marks[temp[i]] >= marks[temp[j]]) {
                indices[k++] = temp[i++];
            } else {
                indices[k++] = temp[j++];
            }
        }
        while (i <= mid) {
            indices[k++] = temp[i++];
        }
        while (j <= right) {
            indices[k++] = temp[j++];
        }
    }
}