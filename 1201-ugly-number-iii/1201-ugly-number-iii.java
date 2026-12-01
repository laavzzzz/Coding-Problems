class Solution {
    public int nthUglyNumber(int n, int a, int b, int c) {
        long lo = 1, hi = 2_000_000_000L;
        long lcmAB = lcm(a, b);
        long lcmBC = lcm(b, c);
        long lcmAC = lcm(a, c);
        long lcmABC = lcm(lcmAB, c);

        while (lo < hi) {
            long mid = lo + (hi - lo) / 2;
            long count = mid / a + mid / b + mid / c
                       - mid / lcmAB - mid / lcmBC - mid / lcmAC
                       + mid / lcmABC;

            if (count < n) {
                lo = mid + 1;
            } else {
                hi = mid;
            }
        }

        return (int) lo;
    }

    private long gcd(long x, long y) {
        return y == 0 ? x : gcd(y, x % y);
    }

    private long lcm(long x, long y) {
        return x / gcd(x, y) * y; // divide first to reduce overflow risk
    }
}