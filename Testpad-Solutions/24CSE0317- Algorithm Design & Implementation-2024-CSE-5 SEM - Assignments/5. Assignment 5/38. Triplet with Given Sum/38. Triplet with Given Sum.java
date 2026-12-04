class Solution {
    public boolean hasTriplet(int[] arr, int k) {
        int n = arr.length;
        for (int i = 0; i < n - 2; i++) {
            int left = i + 1;
            int right = n - 1;
            while (left < right) {
                long sum = (long) arr[i] + arr[left] + arr[right];
                if (sum == k) {
                    return true;
                } else if (sum < k) {
                    left++;
                } else {
                    right--;
                }
            }
        }
        return false;
    }
}