class Solution {
    public int splitArray(int[] nums, int k) {
        int l = 0, r = 0;
        for (int x : nums) {
            l = Math.max(l, x);
            r += x;
        }
        while (l < r) {
            int mid = l + (r - l) / 2;
            int cnt = 1, sum = 0;
            for (int x : nums) {
                if (sum + x > mid) {
                    cnt++;
                    sum = 0;
                }
                sum += x;
            }
            if (cnt <= k) r = mid;
            else l = mid + 1;
        }
        return l;
    }
}
