import java.util.*;

class Solution {
    public double[] medianSlidingWindow(int[] nums, int k) {
        Comparator<Integer> cmp = (a, b) -> nums[a] != nums[b] ? Integer.compare(nums[a], nums[b]) : a - b;
        TreeSet<Integer> lo = new TreeSet<>(cmp), hi = new TreeSet<>(cmp);
        double[] ans = new double[nums.length - k + 1];
        for (int i = 0; i < nums.length; i++) {
            if (i >= k && !lo.remove(i - k)) hi.remove(i - k);
            lo.add(i);
            hi.add(lo.pollLast());
            if (hi.size() > lo.size()) lo.add(hi.pollFirst());
            if (i >= k - 1) ans[i - k + 1] = k % 2 == 1 ? nums[lo.last()] : ((double) nums[lo.last()] + nums[hi.first()]) / 2;
        }
        return ans;
    }
}
