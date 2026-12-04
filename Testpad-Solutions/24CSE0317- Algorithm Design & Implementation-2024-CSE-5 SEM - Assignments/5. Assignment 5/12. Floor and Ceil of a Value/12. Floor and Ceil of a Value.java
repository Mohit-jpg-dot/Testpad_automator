class Solution {
    public int[][] floorCeil(int[] arr, int[] queries) {
        int[][] res = new int[queries.length][2];
        for (int i = 0; i < queries.length; i++) {
            int x = queries[i];
            int floor = findFloor(arr, x);
            int ceil = findCeil(arr, x);
            res[i][0] = floor;
            res[i][1] = ceil;
        }
        return res;
    }
    private int findFloor(int[] arr, int x) {
        int low = 0, high = arr.length - 1;
        int ans = -1;
        while (low <= high) {
            int mid = low + (high - low) / 2;
            if (arr[mid] <= x) {
                ans = arr[mid];
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }
        return ans;
    }
    private int findCeil(int[] arr, int x) {
        int low = 0, high = arr.length - 1;
        int ans = -1;
        while (low <= high) {
            int mid = low + (high - low) / 2;
            if (arr[mid] >= x) {
                ans = arr[mid];
                high = mid - 1;
            } else {
                low = mid + 1;
            }
        }
        return ans;
    }
}