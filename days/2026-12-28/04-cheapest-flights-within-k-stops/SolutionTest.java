import java.util.*;

public class SolutionTest {
    static void check(int n, int[][] f, int s, int d, int k, int exp) {
        int got = new Solution().findCheapestPrice(n, f, s, d, k);
        if (got != exp) throw new AssertionError("n=" + n + " " + Arrays.deepToString(f) + " src=" + s + " dst=" + d + " k=" + k + " expected " + exp + " got " + got);
    }
    static int best;
    static void dfs(int u, int d, int edges, int cost, int k, List<int[]>[] adj, boolean[] vis) {
        if (u == d) { best = Math.min(best, cost); return; }
        if (edges == k + 1) return;
        for (int[] e : adj[u]) {
            if (vis[e[0]]) continue;
            vis[e[0]] = true;
            dfs(e[0], d, edges + 1, cost + e[1], k, adj, vis);
            vis[e[0]] = false;
        }
    }
    static int brute(int n, int[][] f, int s, int d, int k) {
        List<int[]>[] adj = new List[n];
        for (int i = 0; i < n; i++) adj[i] = new ArrayList<>();
        for (int[] e : f) adj[e[0]].add(new int[]{e[1], e[2]});
        best = Integer.MAX_VALUE;
        boolean[] vis = new boolean[n];
        vis[s] = true;
        dfs(s, d, 0, 0, k, adj, vis);
        return best == Integer.MAX_VALUE ? -1 : best;
    }
    public static void main(String[] args) {
        check(4, new int[][]{{0,1,100},{1,2,100},{2,0,100},{1,3,600},{2,3,200}}, 0, 3, 1, 700);
        check(3, new int[][]{{0,1,100},{1,2,100},{0,2,500}}, 0, 2, 1, 200);
        check(3, new int[][]{{0,1,100},{1,2,100},{0,2,500}}, 0, 2, 0, 500);
        check(2, new int[][]{}, 0, 1, 1, -1);
        check(3, new int[][]{{0,1,5},{1,2,5}}, 0, 2, 0, -1);
        check(4, new int[][]{{0,1,1},{0,2,5},{1,2,1},{2,3,1}}, 0, 3, 1, 6);
        check(4, new int[][]{{0,1,1},{0,2,5},{1,2,1},{2,3,1}}, 0, 3, 2, 3);
        Random r = new Random(787);
        for (int t = 0; t < 300; t++) {
            int n = 2 + r.nextInt(5);
            List<int[]> es = new ArrayList<>();
            for (int i = 0; i < n; i++) for (int j = 0; j < n; j++)
                if (i != j && r.nextInt(3) == 0) es.add(new int[]{i, j, 1 + r.nextInt(20)});
            int[][] f = es.toArray(new int[0][]);
            int s = r.nextInt(n), d = r.nextInt(n);
            while (d == s) d = r.nextInt(n);
            int k = r.nextInt(n);
            check(n, f, s, d, k, brute(n, f, s, d, k));
        }
        System.out.println("all tests passed");
    }
}
