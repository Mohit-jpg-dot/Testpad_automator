class Solution {
    public boolean CheckforPalindromeArray(int[] arr) {
        if (arr == null) {
            return false;
        }
        int left = 0;
        int right = arr.length - 1;
        while (left < right) {
            if (arr[left] != arr[right]) {
                return false;
            }
            left++;
            right--;
        }
        return true;
    }
}