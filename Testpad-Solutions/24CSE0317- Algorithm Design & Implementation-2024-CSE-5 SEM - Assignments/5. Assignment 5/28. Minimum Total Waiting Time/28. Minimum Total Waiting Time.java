class Solution {
    public long minWaitingTime(int[] service) {
        java.util.Arrays.sort(service);
        long totalWaiting = 0;
        long currentWaiting = 0;
        for (int i = 0; i < service.length - 1; i++) {
            currentWaiting += service[i];
            totalWaiting += currentWaiting;
        }
        return totalWaiting;
    }
}