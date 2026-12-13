class Solution {
    public long maxProduct(int[] nums) {
        java.util.Arrays.sort(nums);
        int n = nums.length;

        long a0 = nums[0], a1 = nums[1];
        long aLast = nums[n - 1], aSecondLast = nums[n - 2], aThirdLast = nums[n - 3];

        long V_HIGH = 100000, V_LOW = -100000;

        long baseline = Math.max(aLast * aSecondLast * aThirdLast, a0 * a1 * aLast);

        long topPair = aLast * aSecondLast;
        long bottomPair = a0 * a1;
        long mixPair = a0 * aLast;

        long best = baseline;
        best = Math.max(best, topPair * V_HIGH);
        best = Math.max(best, topPair * V_LOW);
        best = Math.max(best, bottomPair * V_HIGH);
        best = Math.max(best, bottomPair * V_LOW);
        best = Math.max(best, mixPair * V_HIGH);
        best = Math.max(best, mixPair * V_LOW);

        return best;
    }
}