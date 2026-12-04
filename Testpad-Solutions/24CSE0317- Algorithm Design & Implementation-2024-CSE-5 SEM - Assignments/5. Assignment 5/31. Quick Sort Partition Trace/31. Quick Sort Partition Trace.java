class Solution {
    private java.util.List<Integer> traces;
    public int[] quickSortTrace(int[] arr) {
        traces = new java.util.ArrayList<>();
        quickSort(arr, 0, arr.length - 1);
        int[] result = new int[traces.size()];
        for (int i = 0; i < traces.size(); i++) {
            result[i] = traces.get(i);
        }
        return result;
    }
    private void quickSort(int[] arr, int low, int high) {
        if (low < high) {
            int p = partition(arr, low, high);
            traces.add(p);
            quickSort(arr, low, p - 1);
            quickSort(arr, p + 1, high);
        }
    }
    private int partition(int[] arr, int low, int high) {
        int pivot = arr[high];
        int i = low - 1;
        for (int j = low; j < high; j++) {
            if (arr[j] <= pivot) {
                i++;
                int temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
            }
        }
        int temp = arr[i + 1];
        arr[i + 1] = arr[high];
        arr[high] = temp;
        return i + 1;
    }
}