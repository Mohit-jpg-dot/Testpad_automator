class Solution {
    public int smallestUnit(String s) {
        int n = s.length();
        int[] lps = new int[n];
        int len = 0;
        int i = 1;
        while (i < n) {
            if (s.charAt(i) == s.charAt(len)) {
                len++;
                lps[i] = len;
                i++;
            } else {
                if (len != 0) {
                    len = lps[len - 1];
                } else {
                    lps[i] = 0;
                    i++;
                }
            }
        }
        int lpsVal = lps[n - 1];
        int p = n - lpsVal;
        if (n % p == 0) {
            return p;
        }
        return n;
    }
}