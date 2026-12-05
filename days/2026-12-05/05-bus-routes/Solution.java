import java.util.*;

class Solution {
    public int numBusesToDestination(int[][] routes, int source, int target) {
        if (source == target) return 0;
        Map<Integer, List<Integer>> map = new HashMap<>();
        for (int i = 0; i < routes.length; i++) {
            for (int x : routes[i]) map.computeIfAbsent(x, k -> new ArrayList<>()).add(i);
        }
        if (!map.containsKey(source) || !map.containsKey(target)) return -1;
        boolean[] vis = new boolean[routes.length];
        Set<Integer> seen = new HashSet<>();
        Queue<Integer> q = new LinkedList<>();
        q.add(source);
        seen.add(source);
        int ans = 0;
        while (!q.isEmpty()) {
            ans++;
            int sz = q.size();
            while (sz-- > 0) {
                int cur = q.poll();
                for (int b : map.get(cur)) {
                    if (vis[b]) continue;
                    vis[b] = true;
                    for (int x : routes[b]) {
                        if (x == target) return ans;
                        if (seen.add(x)) q.add(x);
                    }
                }
            }
        }
        return -1;
    }
}
