import java.util.*;

class Solution {
    public int maximalRectangle(char[][] matrix) {
        int m = matrix.length, n = matrix[0].length;
        int[] h = new int[n];
        int ans = 0;
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                h[j] = matrix[i][j] == '1' ? h[j] + 1 : 0;
            }
            ans = Math.max(ans, largest(h));
        }
        return ans;
    }

    int largest(int[] h) {
        int n = h.length, res = 0;
        Deque<Integer> st = new ArrayDeque<>();
        for (int i = 0; i <= n; i++) {
            int cur = i == n ? 0 : h[i];
            while (!st.isEmpty() && h[st.peek()] >= cur) {
                int ht = h[st.pop()];
                int l = st.isEmpty() ? -1 : st.peek();
                res = Math.max(res, ht * (i - l - 1));
            }
            st.push(i);
        }
        return res;
    }
}
