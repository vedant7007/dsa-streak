import java.util.*;

public class SolutionTest {
    static boolean[] brute(int n, int[][] res, int[][] req) {
        List<int[]> edges = new ArrayList<>();
        boolean[] out = new boolean[req.length];
        for (int j = 0; j < req.length; j++) {
            edges.add(req[j]);
            int[] comp = comps(n, edges);
            boolean ok = true;
            for (int[] r : res) if (comp[r[0]] == comp[r[1]]) ok = false;
            if (ok) out[j] = true;
            else edges.remove(edges.size() - 1);
        }
        return out;
    }

    static int[] comps(int n, List<int[]> edges) {
        int[] c = new int[n];
        Arrays.fill(c, -1);
        for (int s = 0; s < n; s++) {
            if (c[s] != -1) continue;
            Deque<Integer> st = new ArrayDeque<>();
            st.push(s);
            c[s] = s;
            while (!st.isEmpty()) {
                int u = st.pop();
                for (int[] e : edges) {
                    int v = e[0] == u ? e[1] : e[1] == u ? e[0] : -1;
                    if (v >= 0 && c[v] == -1) { c[v] = s; st.push(v); }
                }
            }
        }
        return c;
    }

    static void check(int n, int[][] res, int[][] req, boolean[] exp) {
        boolean[] got = new Solution().friendRequests(n, res, req);
        if (!Arrays.equals(got, exp))
            throw new AssertionError("n=" + n + " res=" + Arrays.deepToString(res) + " req=" + Arrays.deepToString(req)
                    + " expected " + Arrays.toString(exp) + " got " + Arrays.toString(got));
    }

    public static void main(String[] args) {
        check(3, new int[][]{{0, 1}}, new int[][]{{0, 2}, {2, 1}}, new boolean[]{true, false});
        check(3, new int[][]{{0, 1}}, new int[][]{{1, 2}, {0, 2}}, new boolean[]{true, false});
        check(5, new int[][]{{0, 1}, {1, 2}, {2, 3}}, new int[][]{{0, 4}, {1, 2}, {3, 1}, {3, 4}}, new boolean[]{true, false, true, false});
        check(2, new int[][]{}, new int[][]{{0, 1}, {1, 0}}, new boolean[]{true, true});
        check(2, new int[][]{{0, 1}}, new int[][]{{0, 1}, {1, 0}}, new boolean[]{false, false});
        check(4, new int[][]{{0, 3}}, new int[][]{{0, 1}, {1, 2}, {0, 1}, {2, 3}, {1, 3}}, new boolean[]{true, true, true, false, false});
        Random r = new Random(29);
        for (int t = 0; t < 200; t++) {
            int n = 2 + r.nextInt(6);
            int[][] res = new int[r.nextInt(4)][];
            for (int i = 0; i < res.length; i++) { int x = r.nextInt(n), y = r.nextInt(n - 1); if (y >= x) y++; res[i] = new int[]{x, y}; }
            int[][] req = new int[1 + r.nextInt(8)][];
            for (int i = 0; i < req.length; i++) { int x = r.nextInt(n), y = r.nextInt(n - 1); if (y >= x) y++; req[i] = new int[]{x, y}; }
            check(n, res, req, brute(n, res, req));
        }
        System.out.println("all tests passed");
    }
}
