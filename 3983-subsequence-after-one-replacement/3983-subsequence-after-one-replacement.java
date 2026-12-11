class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int n = s.length(), m = t.length();
        int INF = m + 1;

        // left[i] = minimal index in t (exclusive end) needed to match s[0..i-1]
        // as a subsequence, matched greedily from the front
        int[] left = new int[n + 1];
        left[0] = 0;
        int j = 0;
        boolean leftFailed = false;
        for (int i = 1; i <= n; i++) {
            if (leftFailed) {
                left[i] = INF;
                continue;
            }
            char c = s.charAt(i - 1);
            while (j < m && t.charAt(j) != c) j++;
            if (j < m) {
                j++;
                left[i] = j;
            } else {
                left[i] = INF;
                leftFailed = true;
            }
        }

        // right[i] = the starting index in t (inclusive) from which s[i..n-1]
        // matches as a subsequence, matched greedily from the back
        int[] right = new int[n + 1];
        right[n] = m;
        int k = m;
        boolean rightFailed = false;
        for (int i = n - 1; i >= 0; i--) {
            if (rightFailed) {
                right[i] = -1;
                continue;
            }
            char c = s.charAt(i);
            int p = k - 1;
            while (p >= 0 && t.charAt(p) != c) p--;
            if (p >= 0) {
                k = p;
                right[i] = k;
            } else {
                right[i] = -1;
                rightFailed = true;
            }
        }

        // Case 1: no replacement needed at all
        if (left[n] <= m) return true;

        // Case 2: exactly one replacement at position i
        // need a free slot in t between where the prefix match ends and
        // where the suffix match begins
        for (int i = 0; i < n; i++) {
            if (left[i] < right[i + 1]) {
                return true;
            }
        }

        return false;
    }
}