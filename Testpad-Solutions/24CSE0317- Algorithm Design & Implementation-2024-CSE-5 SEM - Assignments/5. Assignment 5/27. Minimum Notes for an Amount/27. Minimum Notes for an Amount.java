class Solution {
    public int minNotes(int amount) {
        int[] notes = {2000, 500, 200, 100, 50, 20, 10, 5, 2, 1};
        int count = 0;
        for (int note : notes) {
            if (amount <= 0) break;
            count += amount / note;
            amount %= note;
        }
        return count;
    }
}