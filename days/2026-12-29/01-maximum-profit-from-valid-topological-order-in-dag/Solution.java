import java.util.*;

class Solution {
    public int maxProfit(int n, int[][] edges, int[] score) {
        int[] pre = new int[n];
        for (int[] e : edges) pre[e[1]] |= 1 << e[0];
        int[] dp = new int[1 << n];
        Arrays.fill(dp, -1);
        dp[0] = 0;
        for (int mask = 0; mask < (1 << n); mask++) {
            if (dp[mask] < 0) continue;
            int pos = Integer.bitCount(mask) + 1;
            for (int i = 0; i < n; i++) {
                if ((mask >> i & 1) == 1 || (pre[i] & mask) != pre[i]) continue;
                int nm = mask | (1 << i);
                dp[nm] = Math.max(dp[nm], dp[mask] + score[i] * pos);
            }
        }
        return dp[(1 << n) - 1];
    }
}
