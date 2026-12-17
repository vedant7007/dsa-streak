import java.util.*;

class Solution {
    public List<Integer> eventualSafeNodes(int[][] graph) {
        int n = graph.length;
        List<List<Integer>> adj = new ArrayList<>();
        for (int i = 0; i < n; i++) adj.add(new ArrayList<>());
        int[] out = new int[n];
        for (int i = 0; i < n; i++) {
            out[i] = graph[i].length;
            for (int j : graph[i]) adj.get(j).add(i);
        }
        Queue<Integer> q = new LinkedList<>();
        for (int i = 0; i < n; i++) if (out[i] == 0) q.add(i);
        boolean[] safe = new boolean[n];
        while (!q.isEmpty()) {
            int cur = q.poll();
            safe[cur] = true;
            for (int p : adj.get(cur)) if (--out[p] == 0) q.add(p);
        }
        List<Integer> ans = new ArrayList<>();
        for (int i = 0; i < n; i++) if (safe[i]) ans.add(i);
        return ans;
    }
}
