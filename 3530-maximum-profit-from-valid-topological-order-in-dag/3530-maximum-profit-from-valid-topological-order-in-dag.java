
import java.util.*;

class Solution {
    public int maxProfit(int n, int[][] edges, int[] score) {

        int[] prereq = new int[n];

        // Store prerequisites of every node
        for (int[] edge : edges) {
            int u = edge[0];
            int v = edge[1];

            prereq[v] |= (1 << u);
        }

        int size = 1 << n;

        long[] dp = new long[size];

        Arrays.fill(dp, Long.MIN_VALUE);

        dp[0] = 0;

        // Try every possible set of processed nodes
        for (int mask = 0; mask < size; mask++) {

            if (dp[mask] == Long.MIN_VALUE) {
                continue;
            }

            int position = Integer.bitCount(mask) + 1;

            // Try adding each unprocessed node
            for (int i = 0; i < n; i++) {

                if ((mask & (1 << i)) == 0) {

                    // Check whether all prerequisites are completed
                    if ((prereq[i] & mask) == prereq[i]) {

                        int newMask = mask | (1 << i);

                        long profit = dp[mask] + 
                                      (long) score[i] * position;

                        dp[newMask] = Math.max(
                            dp[newMask], profit
                        );
                    }
                }
            }
        }

        return (int) dp[size - 1];
    }
}
