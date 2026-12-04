class Solution {
    private void swap(int[] arr, int i, int j) {
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }
    private int partition(int[] arr, int low, int high, int pivotIndex) {
        int pivotValue = arr[pivotIndex];
        swap(arr, pivotIndex, high);
        int storeIndex = low;
        for (int i = low; i < high; i++) {
            if (arr[i] < pivotValue) {
                swap(arr, i, storeIndex);
                storeIndex++;
            }
        }
        swap(arr, storeIndex, high);
        return storeIndex;
    }
    public int kthSmallest(int[] arr, int k) {
        int target = k - 1;
        int low = 0;
        int high = arr.length - 1;
        java.util.Random rand = new java.util.Random();
        while (low <= high) {
            int pivotIndex = low + rand.nextInt(high - low + 1);
            int pivotIndexFinal = partition(arr, low, high, pivotIndex);
            if (pivotIndexFinal == target) {
                return arr[pivotIndexFinal];
            } else if (pivotIndexFinal < target) {
                low = pivotIndexFinal + 1;
            } else {
                high = pivotIndexFinal - 1;
            }
        }
        return -1;
    }
}