import java.util.*;
class Solution {
    public int numIdenticalPairs(int[] nums) {
        int count = 0;
        Map<Integer, Integer> map = new HashMap<>();
        for (int num : nums) {
            int freq = map.getOrDefault(num, 0);
            count += freq;
            map.put(num, freq + 1);
        }
        return count;
    }
}