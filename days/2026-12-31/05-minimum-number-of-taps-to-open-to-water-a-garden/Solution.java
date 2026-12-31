class Solution {
    public int minTaps(int n, int[] ranges) {
        int[] far = new int[n + 1];
        for (int i = 0; i <= n; i++) {
            int l = Math.max(0, i - ranges[i]);
            int r = Math.min(n, i + ranges[i]);
            far[l] = Math.max(far[l], r);
        }
        int ans = 0, end = 0, max = 0;
        for (int i = 0; i < n; i++) {
            max = Math.max(max, far[i]);
            if (i == end) {
                if (max <= i) return -1;
                ans++;
                end = max;
            }
        }
        return ans;
    }
}
