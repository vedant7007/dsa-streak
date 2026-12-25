import java.util.*;

class Solution {
    public boolean find132pattern(int[] nums) {
        int n = nums.length;
        Deque<Integer> st = new ArrayDeque<>();
        long k = Long.MIN_VALUE;
        for (int i = n - 1; i >= 0; i--) {
            if (nums[i] < k) return true;
            while (!st.isEmpty() && st.peek() < nums[i]) k = st.pop();
            st.push(nums[i]);
        }
        return false;
    }
}
