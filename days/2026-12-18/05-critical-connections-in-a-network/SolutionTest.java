import java.util.*;

public class SolutionTest {
    static List<List<Integer>> norm(List<List<Integer>> es) {
        List<List<Integer>> out = new ArrayList<>();
        for (List<Integer> e : es) {
            int a = e.get(0), b = e.get(1);
            out.add(Arrays.asList(Math.min(a, b), Math.max(a, b)));
        }
        out.sort((x, y) -> x.get(0).equals(y.get(0)) ? x.get(1) - y.get(1) : x.get(0) - y.get(0));
        return out;
    }
    static boolean connected(int n, List<List<Integer>> es, int skip) {
        List<List<Integer>> g = new ArrayList<>();
        for (int i = 0; i < n; i++) g.add(new ArrayList<>());
        for (int i = 0; i < es.size(); i++) {
            if (i == skip) continue;
            g.get(es.get(i).get(0)).add(es.get(i).get(1));
            g.get(es.get(i).get(1)).add(es.get(i).get(0));
        }
        boolean[] vis = new boolean[n];
        Deque<Integer> st = new ArrayDeque<>();
        st.push(0);
        vis[0] = true;
        int cnt = 1;
        while (!st.isEmpty()) {
            int u = st.pop();
            for (int v : g.get(u)) if (!vis[v]) { vis[v] = true; cnt++; st.push(v); }
        }
        return cnt == n;
    }
    static List<List<Integer>> brute(int n, List<List<Integer>> es) {
        List<List<Integer>> res = new ArrayList<>();
        for (int i = 0; i < es.size(); i++) if (!connected(n, es, i)) res.add(es.get(i));
        return res;
    }
    static List<List<Integer>> edges(int[][] a) {
        List<List<Integer>> es = new ArrayList<>();
        for (int[] e : a) es.add(Arrays.asList(e[0], e[1]));
        return es;
    }
    static void check(int n, List<List<Integer>> es, List<List<Integer>> exp) {
        List<List<Integer>> got = norm(new Solution().criticalConnections(n, es));
        List<List<Integer>> e = norm(exp);
        if (!got.equals(e)) throw new AssertionError("n=" + n + " edges=" + es + " expected " + e + " got " + got);
    }
    public static void main(String[] args) {
        check(4, edges(new int[][]{{0, 1}, {1, 2}, {2, 0}, {1, 3}}), edges(new int[][]{{1, 3}}));
        check(2, edges(new int[][]{{0, 1}}), edges(new int[][]{{0, 1}}));
        check(3, edges(new int[][]{{0, 1}, {1, 2}, {2, 0}}), edges(new int[][]{}));
        check(5, edges(new int[][]{{0, 1}, {1, 2}, {2, 3}, {3, 4}}), edges(new int[][]{{0, 1}, {1, 2}, {2, 3}, {3, 4}}));
        check(6, edges(new int[][]{{0, 1}, {1, 2}, {2, 0}, {2, 3}, {3, 4}, {4, 5}, {5, 3}}), edges(new int[][]{{2, 3}}));
        check(4, edges(new int[][]{{0, 1}, {0, 2}, {0, 3}}), edges(new int[][]{{0, 1}, {0, 2}, {0, 3}}));
        Random rnd = new Random(1192);
        for (int t = 0; t < 200; t++) {
            int n = 2 + rnd.nextInt(9);
            Set<Long> seen = new HashSet<>();
            List<List<Integer>> es = new ArrayList<>();
            for (int i = 1; i < n; i++) {
                int p = rnd.nextInt(i);
                es.add(Arrays.asList(p, i));
                seen.add((long) p * 100 + i);
            }
            int extra = rnd.nextInt(n + 1);
            for (int i = 0; i < extra; i++) {
                int a = rnd.nextInt(n), b = rnd.nextInt(n);
                if (a == b) continue;
                int x = Math.min(a, b), y = Math.max(a, b);
                if (seen.add((long) x * 100 + y)) es.add(rnd.nextBoolean() ? Arrays.asList(x, y) : Arrays.asList(y, x));
            }
            Collections.shuffle(es, rnd);
            check(n, es, brute(n, es));
        }
        System.out.println("all tests ok");
    }
}
