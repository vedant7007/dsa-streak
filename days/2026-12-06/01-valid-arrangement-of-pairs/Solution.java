import java.util.*;

class Solution {
    public int[][] validArrangement(int[][] pairs) {
        Map<Integer, Deque<Integer>> adj = new HashMap<>();
        Map<Integer, Integer> deg = new HashMap<>();
        for (int[] p : pairs) {
            adj.computeIfAbsent(p[0], k -> new ArrayDeque<>()).push(p[1]);
            deg.put(p[0], deg.getOrDefault(p[0], 0) + 1);
            deg.put(p[1], deg.getOrDefault(p[1], 0) - 1);
        }
        int start = pairs[0][0];
        for (int k : deg.keySet()) {
            if (deg.get(k) == 1) {
                start = k;
                break;
            }
        }
        List<Integer> path = new ArrayList<>();
        Deque<Integer> st = new ArrayDeque<>();
        st.push(start);
        while (!st.isEmpty()) {
            int cur = st.peek();
            Deque<Integer> nxt = adj.get(cur);
            if (nxt != null && !nxt.isEmpty()) {
                st.push(nxt.pop());
            } else {
                path.add(st.pop());
            }
        }
        int n = pairs.length;
        int[][] res = new int[n][2];
        for (int i = 0; i < n; i++) {
            res[i][0] = path.get(n - i);
            res[i][1] = path.get(n - i - 1);
        }
        return res;
    }
}
