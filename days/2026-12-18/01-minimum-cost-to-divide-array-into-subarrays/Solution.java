import java.util.*;

class Solution {
    public long minimumCost(int[] nums, int[] cost, int k) {
        int n = nums.length;
        long[] pn = new long[n + 1], pc = new long[n + 1];
        for (int i = 0; i < n; i++) {
            pn[i + 1] = pn[i] + nums[i];
            pc[i + 1] = pc[i] + cost[i];
        }
        long[] dp = new long[n + 1];
        Arrays.fill(dp, Long.MAX_VALUE);
        dp[0] = 0;
        for (int r = 1; r <= n; r++) {
            for (int l = 0; l < r; l++) {
                long cur = dp[l] + pn[r] * (pc[r] - pc[l]) + (long) k * (pc[n] - pc[l]);
                dp[r] = Math.min(dp[r], cur);
            }
        }
        return dp[n];
    }
}
