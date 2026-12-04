class Solution {
    public int[] selectJobs(int[] deadline, int[] profit) {
        int n = deadline.length;
        java.util.List<Job> jobs = new java.util.ArrayList<>();
        for (int i = 0; i < n; i++) {
            jobs.add(new Job(i + 1, deadline[i], profit[i]));
        }
        jobs.sort((a, b) -> {
            if (b.profit != a.profit) {
                return Integer.compare(b.profit, a.profit);
            }
            return Integer.compare(a.id, b.id);
        });
        int maxDeadline = 0;
        for (int i = 0; i < n; i++) {
            if (deadline[i] > maxDeadline) {
                maxDeadline = deadline[i];
            }
        }
        int[] slot = new int[maxDeadline + 1];
        java.util.Arrays.fill(slot, 0);
        java.util.List<ScheduledJob> scheduled = new java.util.ArrayList<>();
        for (Job job : jobs) {
            for (int j = Math.min(maxDeadline, job.deadline); j > 0; j--) {
                if (slot[j] == 0) {
                    slot[j] = job.id;
                    scheduled.add(new ScheduledJob(j, job.id));
                    break;
                }
            }
        }
        scheduled.sort((a, b) -> Integer.compare(a.day, b.day));
        int[] result = new int[scheduled.size()];
        for (int i = 0; i < scheduled.size(); i++) {
            result[i] = scheduled.get(i).id;
        }
        return result;
    }
    static class Job {
        int id;
        int deadline;
        int profit;
        Job(int id, int deadline, int profit) {
            this.id = id;
            this.deadline = deadline;
            this.profit = profit;
        }
    }
    static class ScheduledJob {
        int day;
        int id;
        ScheduledJob(int day, int id) {
            this.day = day;
            this.id = id;
        }
    }
}