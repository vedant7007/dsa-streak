class Solution {
    public int longestSubarray(int[] nums) {
        int n = nums.length;
        int[] l = new int[n], r = new int[n];
        l[0] = 1;
        for (int i = 1; i < n; i++) l[i] = nums[i] >= nums[i - 1] ? l[i - 1] + 1 : 1;
        r[n - 1] = 1;
        for (int i = n - 2; i >= 0; i--) r[i] = nums[i] <= nums[i + 1] ? r[i + 1] + 1 : 1;
        int ans = 1;
        for (int i = 0; i < n; i++) {
            ans = Math.max(ans, l[i]);
            if (i > 0) ans = Math.max(ans, l[i - 1] + 1);
            if (i < n - 1) ans = Math.max(ans, r[i + 1] + 1);
            if (i > 0 && i < n - 1 && nums[i - 1] <= nums[i + 1]) ans = Math.max(ans, l[i - 1] + 1 + r[i + 1]);
        }
        return ans;
    }
}
