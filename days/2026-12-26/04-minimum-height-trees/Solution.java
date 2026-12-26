import java.util.*;

class Solution {
    public List<Integer> findMinHeightTrees(int n, int[][] edges) {
        List<Integer> res = new ArrayList<>();
        if (n == 1) {
            res.add(0);
            return res;
        }
        List<List<Integer>> adj = new ArrayList<>();
        for (int i = 0; i < n; i++) adj.add(new ArrayList<>());
        int[] deg = new int[n];
        for (int[] e : edges) {
            adj.get(e[0]).add(e[1]);
            adj.get(e[1]).add(e[0]);
            deg[e[0]]++;
            deg[e[1]]++;
        }
        Queue<Integer> q = new LinkedList<>();
        for (int i = 0; i < n; i++) {
            if (deg[i] == 1) q.add(i);
        }
        int left = n;
        while (left > 2) {
            int sz = q.size();
            left -= sz;
            for (int i = 0; i < sz; i++) {
                int cur = q.poll();
                for (int nx : adj.get(cur)) {
                    if (--deg[nx] == 1) q.add(nx);
                }
            }
        }
        res.addAll(q);
        return res;
    }
}
