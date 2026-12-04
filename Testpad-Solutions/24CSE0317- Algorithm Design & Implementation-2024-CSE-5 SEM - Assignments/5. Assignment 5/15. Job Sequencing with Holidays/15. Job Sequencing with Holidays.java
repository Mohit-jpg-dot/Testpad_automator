class Solution {
    public long maxProfit(int[] deadline, int[] profit, int[] holidays) {
        int n = deadline.length;
        Integer[] indices = new Integer[n];
        int maxDeadline = 0;
        for (int i = 0; i < n; i++) {
            indices[i] = i;
            if (deadline[i] > maxDeadline) {
                maxDeadline = deadline[i];
            }
        }
        java.util.Set<Integer> holidaySet = new java.util.HashSet<>();
        if (holidays != null) {
            for (int h : holidays) {
                holidaySet.add(h);
            }
        }
        java.util.Arrays.sort(indices, (a, b) -> Integer.compare(profit[b], profit[a]));
        int[] parent = new int[maxDeadline + 2];
        for (int i = 0; i <= maxDeadline + 1; i++) {
            parent[i] = i;
        }
        long totalProfit = 0;
        for (int i = 0; i < n; i++) {
            int idx = indices[i];
            int d = deadline[idx];
            if (d > maxDeadline) {
                d = maxDeadline;
            }
            int availableDay = find(d, parent, holidaySet);
            if (availableDay > 0) {
                totalProfit += profit[idx];
                parent[availableDay] = find(availableDay - 1, parent, holidaySet);
            }
        }
        return totalProfit;
    }
    private int find(int day, int[] parent, java.util.Set<Integer> holidaySet) {
        if (day <= 0) {
            return 0;
        }
        if (holidaySet.contains(day)) {
            parent[day] = find(day - 1, parent, holidaySet);
            return parent[day];
        }
        if (parent[day] == day) {
            return day;
        }
        return parent[day] = find(parent[day], parent, holidaySet);
    }
}