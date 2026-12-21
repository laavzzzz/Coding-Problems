
import java.util.*;

class Solution {
    String s1, s2;
    int n, m;
    Boolean[][][] dp;

    public boolean possiblyEquals(String s1, String s2) {
        this.s1 = s1;
        this.s2 = s2;
        n = s1.length();
        m = s2.length();

        dp = new Boolean[n + 1][m + 1][2001];

        return solve(0, 0, 0);
    }

    boolean solve(int i, int j, int diff) {
        int offset = 1000;

        if (i == n && j == m) {
            return diff == 0;
        }

        if (dp[i][j][diff + offset] != null) {
            return dp[i][j][diff + offset];
        }

        boolean ans = false;

        // Read digits from s1
        if (i < n && Character.isDigit(s1.charAt(i))) {
            int num = 0;
            for (int k = i; k < n && k < i + 3 && Character.isDigit(s1.charAt(k)); k++) {
                num = num * 10 + (s1.charAt(k) - '0');
                if (solve(k + 1, j, diff + num)) {
                    return dp[i][j][diff + offset] = true;
                }
            }
        }

        // Read digits from s2
        if (j < m && Character.isDigit(s2.charAt(j))) {
            int num = 0;
            for (int k = j; k < m && k < j + 3 && Character.isDigit(s2.charAt(k)); k++) {
                num = num * 10 + (s2.charAt(k) - '0');
                if (solve(i, k + 1, diff - num)) {
                    return dp[i][j][diff + offset] = true;
                }
            }
        }

        // Match letters
        if (diff > 0 && j < m && Character.isLetter(s2.charAt(j))) {
            ans = solve(i, j + 1, diff - 1);
        } 
        else if (diff < 0 && i < n && Character.isLetter(s1.charAt(i))) {
            ans = solve(i + 1, j, diff + 1);
        } 
        else if (diff == 0 && i < n && j < m &&
                 Character.isLetter(s1.charAt(i)) &&
                 Character.isLetter(s2.charAt(j)) &&
                 s1.charAt(i) == s2.charAt(j)) {
            ans = solve(i + 1, j + 1, 0);
        }

        return dp[i][j][diff + offset] = ans;
    }
}
