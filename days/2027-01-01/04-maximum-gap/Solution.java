class Solution {
    public int maximumGap(int[] nums) {
        int n = nums.length;
        if (n < 2) return 0;
        int min = Integer.MAX_VALUE, max = Integer.MIN_VALUE;
        for (int x : nums) {
            min = Math.min(min, x);
            max = Math.max(max, x);
        }
        if (min == max) return 0;
        int sz = Math.max(1, (max - min) / (n - 1));
        int m = (max - min) / sz + 1;
        int[] lo = new int[m], hi = new int[m];
        boolean[] used = new boolean[m];
        for (int x : nums) {
            int b = (x - min) / sz;
            if (!used[b]) {
                lo[b] = x;
                hi[b] = x;
                used[b] = true;
            } else {
                lo[b] = Math.min(lo[b], x);
                hi[b] = Math.max(hi[b], x);
            }
        }
        int ans = 0, prev = min;
        for (int i = 0; i < m; i++) {
            if (!used[i]) continue;
            ans = Math.max(ans, lo[i] - prev);
            prev = hi[i];
        }
        return ans;
    }
}
