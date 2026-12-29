class Solution {
    public int shortestSubarray(int[] nums, int k) {
        int n = nums.length;
        long[] pre = new long[n + 1];
        for (int i = 0; i < n; i++) pre[i + 1] = pre[i] + nums[i];
        int[] dq = new int[n + 1];
        int h = 0, t = 0;
        int ans = n + 1;
        for (int i = 0; i <= n; i++) {
            while (h < t && pre[i] - pre[dq[h]] >= k) {
                ans = Math.min(ans, i - dq[h]);
                h++;
            }
            while (h < t && pre[dq[t - 1]] >= pre[i]) t--;
            dq[t++] = i;
        }
        return ans == n + 1 ? -1 : ans;
    }
}
