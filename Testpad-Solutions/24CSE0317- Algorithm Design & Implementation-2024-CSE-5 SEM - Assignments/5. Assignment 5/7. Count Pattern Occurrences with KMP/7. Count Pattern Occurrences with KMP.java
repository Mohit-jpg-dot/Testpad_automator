class Solution {
    public int[] countAll(String text, String[] patterns) {
        int[] result = new int[patterns.length];
        for (int i = 0; i < patterns.length; i++) {
            result[i] = countOccurrences(text, patterns[i]);
        }
        return result;
    }
    private int countOccurrences(String text, String pattern) {
        int n = text.length();
        int m = pattern.length();
        if (m == 0 || m > n) return 0;
        int[] lps = computeLPS(pattern);
        int count = 0;
        int i = 0; // index for text
        int j = 0; // index for pattern
        while (i < n) {
            if (pattern.charAt(j) == text.charAt(i)) {
                i++;
                j++;
            }
            if (j == m) {
                count++;
                j = lps[j - 1];
            } else if (i < n && pattern.charAt(j) != text.charAt(i)) {
                if (j != 0) {
                    j = lps[j - 1];
                } else {
                    i++;
                }
            }
        }
        return count;
    }
    private int[] computeLPS(String pattern) {
        int m = pattern.length();
        int[] lps = new int[m];
        int len = 0;
        int i = 1;
        lps[0] = 0;
        while (i < m) {
            if (pattern.charAt(i) == pattern.charAt(len)) {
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
        return lps;
    }
}