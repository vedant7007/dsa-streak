import java.util.*;

class Solution {
    public int jobScheduling(int[] startTime, int[] endTime, int[] profit) {
        int n = startTime.length;
        int[][] jobs = new int[n][];
        for (int i = 0; i < n; i++) jobs[i] = new int[]{startTime[i], endTime[i], profit[i]};
        Arrays.sort(jobs, (a, b) -> a[1] - b[1]);
        int[] dp = new int[n + 1];
        for (int i = 1; i <= n; i++) {
            int s = jobs[i - 1][0];
            int l = 0, r = i - 1;
            while (l < r) {
                int mid = (l + r + 1) / 2;
                if (jobs[mid - 1][1] <= s) l = mid;
                else r = mid - 1;
            }
            dp[i] = Math.max(dp[i - 1], dp[l] + jobs[i - 1][2]);
        }
        return dp[n];
    }
}
