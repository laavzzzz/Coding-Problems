class Solution {
    public int longestSubarray(int[] nums) {
        int n = nums.length;
        if (n == 1) return 1;

        int[] left = new int[n];  // longest non-decreasing run ending at i
        int[] right = new int[n]; // longest non-decreasing run starting at i

        left[0] = 1;
        for (int i = 1; i < n; i++) {
            left[i] = (nums[i] >= nums[i - 1]) ? left[i - 1] + 1 : 1;
        }

        right[n - 1] = 1;
        for (int i = n - 2; i >= 0; i--) {
            right[i] = (nums[i] <= nums[i + 1]) ? right[i + 1] + 1 : 1;
        }

        int ans = 1;

        for (int i = 0; i < n; i++) {
            int prevLen = (i > 0) ? left[i - 1] : 0;
            int nextLen = (i < n - 1) ? right[i + 1] : 0;

            int candidate;
            if (i == 0 || i == n - 1 || nums[i - 1] <= nums[i + 1]) {
                candidate = prevLen + 1 + nextLen;
            } else {
                candidate = Math.max(prevLen, nextLen) + 1;
            }

            ans = Math.max(ans, candidate);
        }

        return ans;
    }
}