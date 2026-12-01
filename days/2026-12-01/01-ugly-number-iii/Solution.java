class Solution {
    public int nthUglyNumber(int n, int a, int b, int c) {
        long ab = lcm(a, b), bc = lcm(b, c), ac = lcm(a, c), abc = lcm(ab, c);
        long l = 1, r = 2000000000L;
        while (l < r) {
            long mid = l + (r - l) / 2;
            long cnt = mid / a + mid / b + mid / c - mid / ab - mid / bc - mid / ac + mid / abc;
            if (cnt >= n) r = mid;
            else l = mid + 1;
        }
        return (int) l;
    }

    long gcd(long x, long y) {
        return y == 0 ? x : gcd(y, x % y);
    }

    long lcm(long x, long y) {
        return x / gcd(x, y) * y;
    }
}
