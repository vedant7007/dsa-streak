import java.util.*;

public class SolutionTest {
    static boolean[] reach(int[][] g, int src) {
        boolean[] vis = new boolean[g.length];
        Deque<Integer> st = new ArrayDeque<>();
        for (int v : g[src]) if (!vis[v]) { vis[v] = true; st.push(v); }
        while (!st.isEmpty()) {
            int u = st.pop();
            for (int v : g[u]) if (!vis[v]) { vis[v] = true; st.push(v); }
        }
        return vis;
    }
    static List<Integer> brute(int[][] g) {
        int n = g.length;
        boolean[][] r = new boolean[n][];
        for (int i = 0; i < n; i++) r[i] = reach(g, i);
        List<Integer> res = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            boolean ok = !r[i][i];
            for (int v = 0; v < n && ok; v++) if (r[i][v] && r[v][v]) ok = false;
            if (ok) res.add(i);
        }
        return res;
    }
    static void check(int[][] g, List<Integer> exp) {
        List<Integer> got = new Solution().eventualSafeNodes(g);
        if (!got.equals(exp)) throw new AssertionError("graph=" + Arrays.deepToString(g) + " expected " + exp + " got " + got);
    }
    public static void main(String[] args) {
        check(new int[][]{{1, 2}, {2, 3}, {5}, {0}, {5}, {}, {}}, Arrays.asList(2, 4, 5, 6));
        check(new int[][]{{1, 2, 3, 4}, {1, 2}, {3, 4}, {0, 4}, {}}, Arrays.asList(4));
        check(new int[][]{{}}, Arrays.asList(0));
        check(new int[][]{{0}}, Arrays.asList());
        check(new int[][]{{1}, {0}, {}}, Arrays.asList(2));
        check(new int[][]{{1}, {2}, {}}, Arrays.asList(0, 1, 2));
        int n = 10000;
        int[][] chain = new int[n][];
        for (int i = 0; i < n - 1; i++) chain[i] = new int[]{i + 1};
        chain[n - 1] = new int[]{};
        List<Integer> all = new ArrayList<>();
        for (int i = 0; i < n; i++) all.add(i);
        check(chain, all);
        Random rnd = new Random(802);
        for (int t = 0; t < 200; t++) {
            int m = 1 + rnd.nextInt(7);
            int[][] g = new int[m][];
            for (int i = 0; i < m; i++) {
                List<Integer> e = new ArrayList<>();
                for (int j = 0; j < m; j++) if (rnd.nextInt(4) == 0) e.add(j);
                g[i] = e.stream().mapToInt(x -> x).toArray();
            }
            check(g, brute(g));
        }
        System.out.println("all tests ok");
    }
}
