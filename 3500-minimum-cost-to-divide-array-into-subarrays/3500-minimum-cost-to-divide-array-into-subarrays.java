class Solution {
    public long minimumCost(int[] nums, int[] cost, int k) {
        int n = nums.length;

        long[] prefixNums = new long[n]; // prefixNums[i] = nums[0] + ... + nums[i]
        prefixNums[0] = nums[0];
        for (int i = 1; i < n; i++) {
            prefixNums[i] = prefixNums[i - 1] + nums[i];
        }

        long[] prefixCost = new long[n + 1]; // prefixCost[i] = cost[0] + ... + cost[i-1]
        for (int i = 0; i < n; i++) {
            prefixCost[i + 1] = prefixCost[i] + cost[i];
        }

        long totalCost = prefixCost[n];
        long[] suffixCostSum = new long[n]; // suffixCostSum[l] = cost[l] + ... + cost[n-1]
        for (int l = 0; l < n; l++) {
            suffixCostSum[l] = totalCost - prefixCost[l];
        }

        long[] dp = new long[n + 1];
        dp[0] = 0;

        for (int j = 1; j <= n; j++) {
            long best = Long.MAX_VALUE;
            long pNums = prefixNums[j - 1];
            for (int l = 0; l < j; l++) {
                long candidate = dp[l]
                        + pNums * (prefixCost[j] - prefixCost[l])
                        + (long) k * suffixCostSum[l];
                best = Math.min(best, candidate);
            }
            dp[j] = best;
        }

        return dp[n];
    }
}