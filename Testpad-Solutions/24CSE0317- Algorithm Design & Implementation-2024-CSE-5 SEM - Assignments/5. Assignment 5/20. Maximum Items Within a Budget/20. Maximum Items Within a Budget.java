class Solution {
    public int maxItems(int[] prices, int budget) {
        java.util.Arrays.sort(prices);
        long currentBudget = budget;
        int count = 0;
        for (int price : prices) {
            if (currentBudget >= price) {
                currentBudget -= price;
                count++;
            } else {
                break;
            }
        }
        return count;
    }
}