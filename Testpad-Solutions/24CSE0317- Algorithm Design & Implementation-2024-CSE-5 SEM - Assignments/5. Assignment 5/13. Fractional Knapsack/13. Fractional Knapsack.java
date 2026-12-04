class Solution {
    public double maxValue(int[] values, int[] weights, int W) {
        int n = values.length;
        java.util.List<Item> items = new java.util.ArrayList<>();
        for (int i = 0; i < n; i++) {
            items.add(new Item(values[i], weights[i]));
        }
        java.util.Collections.sort(items, new java.util.Comparator<Item>() {
            @Override
            public int compare(Item a, Item b) {
                double r1 = (double) b.value / b.weight;
                double r2 = (double) a.value / a.weight;
                return Double.compare(r1, r2);
            }
        });
        double totalValue = 0.0;
        long currentWeight = W;
        for (int i = 0; i < n; i++) {
            if (items.get(i).weight <= currentWeight) {
                currentWeight -= items.get(i).weight;
                totalValue += items.get(i).value;
            } else {
                double fraction = (double) currentWeight / items.get(i).weight;
                totalValue += items.get(i).value * fraction;
                break;
            }
        }
        return totalValue;
    }
    static class Item {
        int value, weight;
        Item(int v, int w) {
            this.value = v;
            this.weight = w;
        }
    }
}