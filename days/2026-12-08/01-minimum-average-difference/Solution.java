class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;
        long total = 0;
        for (int x : nums) total += x;
        long sum = 0, min = Long.MAX_VALUE;
        int ans = 0;
        for (int i = 0; i < n; i++) {
            sum += nums[i];
            long l = sum / (i + 1);
            long r = i == n - 1 ? 0 : (total - sum) / (n - i - 1);
            long d = Math.abs(l - r);
            if (d < min) {
                min = d;
                ans = i;
            }
        }
        return ans;
    }
}
