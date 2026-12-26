import java.util.*;

public class SolutionTest {
    static List<Integer> brute(int n, int[][] edges) {
        List<List<Integer>> adj = new ArrayList<>();
        for (int i = 0; i < n; i++) adj.add(new ArrayList<>());
        for (int[] e : edges) { adj.get(e[0]).add(e[1]); adj.get(e[1]).add(e[0]); }
        int[] h = new int[n];
        int best = Integer.MAX_VALUE;
        for (int s = 0; s < n; s++) {
            int[] d = new int[n];
            Arrays.fill(d, -1);
            d[s] = 0;
            ArrayDeque<Integer> q = new ArrayDeque<>();
            q.add(s);
            int mx = 0;
            while (!q.isEmpty()) {
                int u = q.poll();
                mx = Math.max(mx, d[u]);
                for (int v : adj.get(u)) if (d[v] < 0) { d[v] = d[u] + 1; q.add(v); }
            }
            h[s] = mx;
            best = Math.min(best, mx);
        }
        List<Integer> res = new ArrayList<>();
        for (int i = 0; i < n; i++) if (h[i] == best) res.add(i);
        return res;
    }
    static void check(int n, int[][] edges, List<Integer> exp) {
        List<Integer> got = new ArrayList<>(new Solution().findMinHeightTrees(n, edges));
        Collections.sort(got);
        List<Integer> e = new ArrayList<>(exp);
        Collections.sort(e);
        if (!got.equals(e)) throw new AssertionError("n=" + n + " " + Arrays.deepToString(edges) + " expected " + e + " got " + got);
    }
    public static void main(String[] args) {
        check(4, new int[][]{{1, 0}, {1, 2}, {1, 3}}, Arrays.asList(1));
        check(6, new int[][]{{3, 0}, {3, 1}, {3, 2}, {3, 4}, {5, 4}}, Arrays.asList(3, 4));
        check(1, new int[][]{}, Arrays.asList(0));
        check(2, new int[][]{{0, 1}}, Arrays.asList(0, 1));
        check(3, new int[][]{{0, 1}, {1, 2}}, Arrays.asList(1));
        int n = 20000;
        int[][] line = new int[n - 1][];
        for (int i = 0; i + 1 < n; i++) line[i] = new int[]{i, i + 1};
        check(n, line, Arrays.asList(9999, 10000));
        Random r = new Random(310);
        for (int t = 0; t < 200; t++) {
            int m = 1 + r.nextInt(12);
            int[][] ed = new int[m - 1][];
            for (int i = 1; i < m; i++) ed[i - 1] = r.nextBoolean() ? new int[]{i, r.nextInt(i)} : new int[]{r.nextInt(i), i};
            int[] perm = new int[m];
            for (int i = 0; i < m; i++) perm[i] = i;
            for (int i = m - 1; i > 0; i--) { int j = r.nextInt(i + 1); int tmp = perm[i]; perm[i] = perm[j]; perm[j] = tmp; }
            for (int[] e : ed) { e[0] = perm[e[0]]; e[1] = perm[e[1]]; }
            check(m, ed, brute(m, ed));
        }
        System.out.println("all tests passed");
    }
}
