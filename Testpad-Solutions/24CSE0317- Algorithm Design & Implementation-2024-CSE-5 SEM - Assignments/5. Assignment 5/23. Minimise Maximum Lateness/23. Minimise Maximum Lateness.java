class Solution {
    public long minMaxLateness(int[] time, int[] deadline) {
        int n = time.length;
        Integer[] indices = new Integer[n];
        for (int i = 0; i < n; i++) {
            indices[i] = i;
        }
        java.util.Arrays.sort(indices, (a, b) -> Long.compare(deadline[a], deadline[b]));
        long currentTime = 0;
        long maxLateness = 0;
        for (int i = 0; i < n; i++) {
            int idx = indices[i];
            currentTime += time[idx];
            long lateness = currentTime - deadline[idx];
            if (lateness > maxLateness) {
                maxLateness = lateness;
            }
        }
        return maxLateness;
    }
}