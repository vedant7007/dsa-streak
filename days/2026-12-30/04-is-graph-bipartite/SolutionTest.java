import java.util.*;

public class SolutionTest {
    static boolean brute(int[][] g) {
        int n = g.length;
        for (int mask = 0; mask < (1 << n); mask++) {
            boolean ok = true;
            for (int u = 0; u < n && ok; u++)
                for (int v : g[u]) if (((mask >> u) & 1) == ((mask >> v) & 1)) { ok = false; break; }
            if (ok) return true;
        }
        return false;
    }

    static void check(int[][] g, boolean exp) {
        boolean got = new Solution().isBipartite(g);
        if (got != exp) throw new AssertionError("graph=" + Arrays.deepToString(g) + " expected " + exp + " got " + got);
    }

    public static void main(String[] args) {
        check(new int[][]{{1, 2, 3}, {0, 2}, {0, 1, 3}, {0, 2}}, false);
        check(new int[][]{{1, 3}, {0, 2}, {1, 3}, {0, 2}}, true);
        check(new int[][]{{}}, true);
        check(new int[][]{{}, {}, {}}, true);
        check(new int[][]{{1}, {0}, {3, 4}, {2, 4}, {2, 3}}, false);
        check(new int[][]{{1}, {0, 2}, {1}, {}, {5}, {4}}, true);
        Random rnd = new Random(5);
        for (int it = 0; it < 200; it++) {
            int n = 1 + rnd.nextInt(8);
            List<List<Integer>> adj = new ArrayList<>();
            for (int i = 0; i < n; i++) adj.add(new ArrayList<>());
            for (int u = 0; u < n; u++)
                for (int v = u + 1; v < n; v++)
                    if (rnd.nextInt(4) == 0) { adj.get(u).add(v); adj.get(v).add(u); }
            int[][] g = new int[n][];
            for (int i = 0; i < n; i++) g[i] = adj.get(i).stream().mapToInt(x -> x).toArray();
            check(g, brute(g));
        }
        System.out.println("all tests ok");
    }
}
