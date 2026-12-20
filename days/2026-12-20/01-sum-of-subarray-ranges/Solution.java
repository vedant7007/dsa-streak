import java.util.*;

class Solution {
    public long subArrayRanges(int[] nums) {
        int n = nums.length;
        long res = 0;
        Deque<Integer> st = new ArrayDeque<>();
        for (int i = 0; i <= n; i++) {
            while (!st.isEmpty() && (i == n || nums[st.peek()] < nums[i])) {
                int mid = st.pop();
                int l = st.isEmpty() ? -1 : st.peek();
                res += (long) nums[mid] * (mid - l) * (i - mid);
            }
            st.push(i);
        }
        st.clear();
        for (int i = 0; i <= n; i++) {
            while (!st.isEmpty() && (i == n || nums[st.peek()] > nums[i])) {
                int mid = st.pop();
                int l = st.isEmpty() ? -1 : st.peek();
                res -= (long) nums[mid] * (mid - l) * (i - mid);
            }
            st.push(i);
        }
        return res;
    }
}
