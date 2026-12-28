import java.util.*;

class Solution {
    public int findCheapestPrice(int n, int[][] flights, int src, int dst, int k) {
        int INF = Integer.MAX_VALUE;
        int[] dist = new int[n];
        Arrays.fill(dist, INF);
        dist[src] = 0;
        for (int i = 0; i <= k; i++) {
            int[] tmp = dist.clone();
            for (int[] f : flights) {
                if (dist[f[0]] == INF) continue;
                tmp[f[1]] = Math.min(tmp[f[1]], dist[f[0]] + f[2]);
            }
            dist = tmp;
        }
        return dist[dst] == INF ? -1 : dist[dst];
    }
}
