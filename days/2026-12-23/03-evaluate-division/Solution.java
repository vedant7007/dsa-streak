import java.util.*;

class Solution {
    public double[] calcEquation(List<List<String>> equations, double[] values, List<List<String>> queries) {
        Map<String, Map<String, Double>> adj = new HashMap<>();
        for (int i = 0; i < equations.size(); i++) {
            String a = equations.get(i).get(0), b = equations.get(i).get(1);
            adj.computeIfAbsent(a, x -> new HashMap<>()).put(b, values[i]);
            adj.computeIfAbsent(b, x -> new HashMap<>()).put(a, 1.0 / values[i]);
        }
        double[] res = new double[queries.size()];
        for (int i = 0; i < queries.size(); i++) {
            String c = queries.get(i).get(0), d = queries.get(i).get(1);
            if (!adj.containsKey(c) || !adj.containsKey(d)) res[i] = -1.0;
            else res[i] = dfs(c, d, adj, new HashSet<>());
        }
        return res;
    }
    double dfs(String cur, String t, Map<String, Map<String, Double>> adj, Set<String> vis) {
        if (cur.equals(t)) return 1.0;
        vis.add(cur);
        for (Map.Entry<String, Double> e : adj.get(cur).entrySet()) {
            if (vis.contains(e.getKey())) continue;
            double r = dfs(e.getKey(), t, adj, vis);
            if (r != -1.0) return r * e.getValue();
        }
        return -1.0;
    }
}
