class Solution {
    public int[] searchRange(int[] nums, int target) {
        int l = lower(nums, target);
        if (l == nums.length || nums[l] != target) return new int[]{-1, -1};
        int r = lower(nums, target + 1) - 1;
        return new int[]{l, r};
    }

    int lower(int[] nums, int x) {
        int l = 0, r = nums.length;
        while (l < r) {
            int mid = l + (r - l) / 2;
            if (nums[mid] < x) l = mid + 1;
            else r = mid;
        }
        return l;
    }
}
