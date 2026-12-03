import java.util.*;

class Solution {
    public int[] sortItems(int n, int m, int[] group, List<List<Integer>> beforeItems) {
        for (int i = 0; i < n; i++) {
            if (group[i] == -1) group[i] = m++;
        }
        List<List<Integer>> adj = new ArrayList<>();
        List<List<Integer>> gadj = new ArrayList<>();
        for (int i = 0; i < n; i++) adj.add(new ArrayList<>());
        for (int i = 0; i < m; i++) gadj.add(new ArrayList<>());
        int[] in = new int[n];
        int[] gin = new int[m];
        for (int i = 0; i < n; i++) {
            for (int p : beforeItems.get(i)) {
                adj.get(p).add(i);
                in[i]++;
                if (group[p] != group[i]) {
                    gadj.get(group[p]).add(group[i]);
                    gin[group[i]]++;
                }
            }
        }
        List<Integer> items = topo(adj, in);
        List<Integer> groups = topo(gadj, gin);
        if (items.size() < n || groups.size() < m) return new int[0];
        List<List<Integer>> b = new ArrayList<>();
        for (int i = 0; i < m; i++) b.add(new ArrayList<>());
        for (int x : items) b.get(group[x]).add(x);
        int[] res = new int[n];
        int k = 0;
        for (int g : groups) {
            for (int x : b.get(g)) res[k++] = x;
        }
        return res;
    }

    private List<Integer> topo(List<List<Integer>> adj, int[] in) {
        Queue<Integer> q = new LinkedList<>();
        for (int i = 0; i < in.length; i++) {
            if (in[i] == 0) q.add(i);
        }
        List<Integer> ans = new ArrayList<>();
        while (!q.isEmpty()) {
            int cur = q.poll();
            ans.add(cur);
            for (int nx : adj.get(cur)) {
                if (--in[nx] == 0) q.add(nx);
            }
        }
        return ans;
    }
}
