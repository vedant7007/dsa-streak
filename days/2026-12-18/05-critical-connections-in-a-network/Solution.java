import java.util.*;

class Solution {
    List<Integer>[] adj;
    int[] tin, low;
    int timer = 1;
    List<List<Integer>> res = new ArrayList<>();

    public List<List<Integer>> criticalConnections(int n, List<List<Integer>> connections) {
        adj = new ArrayList[n];
        for (int i = 0; i < n; i++) adj[i] = new ArrayList<>();
        for (List<Integer> e : connections) {
            adj[e.get(0)].add(e.get(1));
            adj[e.get(1)].add(e.get(0));
        }
        tin = new int[n];
        low = new int[n];
        dfs(0, -1);
        return res;
    }

    void dfs(int u, int p) {
        tin[u] = low[u] = timer++;
        for (int v : adj[u]) {
            if (v == p) continue;
            if (tin[v] == 0) {
                dfs(v, u);
                low[u] = Math.min(low[u], low[v]);
                if (low[v] > tin[u]) res.add(Arrays.asList(u, v));
            } else {
                low[u] = Math.min(low[u], tin[v]);
            }
        }
    }
}
