class Solution {
    public int longestArithmetic(int[] nums) {
        int n = nums.length;
        int[] d = new int[n]; // d[i] = nums[i] - nums[i-1], for i >= 1
        for (int i = 1; i < n; i++) {
            d[i] = nums[i] - nums[i - 1];
        }

        int[] f = new int[n]; // f[i] = longest arithmetic run ENDING at i (original data)
        int[] g = new int[n]; // g[i] = longest arithmetic run STARTING at i (original data)

        f[0] = 1;
        for (int i = 1; i < n; i++) f[i] = 2;
        for (int i = 2; i < n; i++) {
            if (d[i] == d[i - 1]) f[i] = f[i - 1] + 1;
        }

        g[n - 1] = 1;
        for (int i = 0; i < n - 1; i++) g[i] = 2;
        for (int i = n - 3; i >= 0; i--) {
            if (d[i + 1] == d[i + 2]) g[i] = g[i + 1] + 1;
        }

        int ans = 1;
        for (int i = 0; i < n; i++) {
            ans = Math.max(ans, Math.max(f[i], g[i]));

            if (i > 0) ans = Math.max(ans, f[i - 1] + 1);
            if (i + 1 < n) ans = Math.max(ans, g[i + 1] + 1);

            if (i > 0 && i < n - 1) {
                long diff = (long) nums[i + 1] - nums[i - 1];
                if (diff % 2 == 0) {
                    long midDiff = diff / 2;
                    int k = 3; // nums[i-1], replaced value, nums[i+1]

                    if (i > 1 && midDiff == d[i - 1]) {
                        k += f[i - 1] - 1; // extend further left, matching diff
                    }
                    if (i < n - 2 && midDiff == d[i + 2]) {
                        k += g[i + 1] - 1; // extend further right, matching diff
                    }

                    ans = Math.max(ans, k);
                }
            }
        }

        return ans;
    }
}