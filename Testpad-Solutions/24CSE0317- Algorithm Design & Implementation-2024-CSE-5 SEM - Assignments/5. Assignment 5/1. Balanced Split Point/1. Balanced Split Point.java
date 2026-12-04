class Solution {
    public int bestSplit(int[] arr) {
        int n = arr.length;
        long totalSum = 0;
        for (int x : arr) {
            totalSum += x;
        }
        long leftSum = 0;
        long minDiff = Long.MAX_VALUE;
        int bestIndex = 0;
        for (int i = 0; i < n - 1; i++) {
            leftSum += arr[i];
            long rightSum = totalSum - leftSum;
            long diff = Math.abs(leftSum - rightSum);
            if (diff < minDiff) {
                minDiff = diff;
                bestIndex = i;
            }
        }
        return bestIndex;
    }
}