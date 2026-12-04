class Solution {
    public long maxWater(int[] height) {
        int left = 0;
        int right = height.length - 1;
        long maxArea = 0;
        while (left < right) {
            long currentArea = (long) Math.min(height[left], height[right]) * (right - left);
            if (currentArea > maxArea) {
                maxArea = currentArea;
            }
            if (height[left] < height[right]) {
                left++;
            } else {
                right--;
            }
        }
        return maxArea;
    }
}