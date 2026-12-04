import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.StringTokenizer;
import java.util.Arrays;
class Solution {
    public int happyChildren(int[] greed, int[] cookies) {
        Arrays.sort(greed);
        Arrays.sort(cookies);
        int i = 0, j = 0;
        while (i < greed.length && j < cookies.length) {
            if (cookies[j] >= greed[i]) {
                i++;
            }
            j++;
        }
        return i;
    }
}