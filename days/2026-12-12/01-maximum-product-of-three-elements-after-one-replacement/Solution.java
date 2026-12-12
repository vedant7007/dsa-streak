class Solution {
    public long maxProduct(int[] nums) {
        long a = 0, b = 0;
        for (int x : nums) {
            long v = Math.abs(x);
            if (v > a) {
                b = a;
                a = v;
            } else if (v > b) b = v;
        }
        return a * b * 100000;
    }
}
