class Solution {
    public int minCharsToAdd(String s) {
        if (s == null || s.length() <= 1) {
            return 0;
        }
        StringBuilder rev = new StringBuilder(s).reverse();
        String combined = s + "#" + rev.toString();
        int n = combined.length();
        int[] lps = new int[n];
        int len = 0;
        int i = 1;
        while (i < n) {
            if (combined.charAt(i) == combined.charAt(len)) {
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
        int longestPalindromicPrefixLength = lps[n - 1];
        return s.length() - longestPalindromicPrefixLength;
    }
}