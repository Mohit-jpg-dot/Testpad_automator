class Solution {
    public long firstOccurrenceSum(int[] arr, int[] queries) {
        long sum = 0;
        for (int q : queries) {
            int idx = findFirstOccurrence(arr, q);
            sum += idx;
        }
        return sum;
    }
    private int findFirstOccurrence(int[] arr, int x) {
        int low = 0, high = arr.length - 1;
        int result = -1;
        while (low <= high) {
            int mid = low + (high - low) / 2;
            if (arr[mid] == x) {
                result = mid;
                high = mid - 1; // Try to find earlier occurrence on the left
            } else if (arr[mid] < x) {
                // Since array is descending, smaller elements are to the right
                high = mid - 1;
            } else {
                // Larger elements are to the left
                low = mid + 1;
            }
        }
        return result;
    }
}