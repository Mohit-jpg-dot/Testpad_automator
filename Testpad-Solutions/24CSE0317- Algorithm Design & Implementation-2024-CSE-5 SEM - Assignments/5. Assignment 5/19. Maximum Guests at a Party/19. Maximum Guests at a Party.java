class Solution {
    public int[] maxGuests(int[] arrival, int[] departure) {
        int n = arrival.length;
        int[] arr = arrival.clone();
        int[] dep = departure.clone();
        java.util.Arrays.sort(arr);
        java.util.Arrays.sort(dep);
        int i = 0, j = 0;
        int currentGuests = 0;
        int maxGuests = 0;
        int earliestTime = -1;
        while (i < n && j < n) {
            if (arr[i] <= dep[j]) {
                currentGuests++;
                if (currentGuests > maxGuests) {
                    maxGuests = currentGuests;
                    earliestTime = arr[i];
                }
                i++;
            } else {
                currentGuests--;
                j++;
            }
        }
        return new int[] { maxGuests, earliestTime };
    }
}