import java.util.*;

public class SolutionTest {
    static boolean isTree(int[][] edges, int skip, int n) {
        List<List<Integer>> adj = new ArrayList<>();
        for (int i = 0; i <= n; i++) adj.add(new ArrayList<>());
        for (int i = 0; i < edges.length; i++) {
            if (i == skip) continue;
            adj.get(edges[i][0]).add(edges[i][1]);
            adj.get(edges[i][1]).add(edges[i][0]);
        }
        boolean[] vis = new boolean[n + 1];
        Deque<Integer> st = new ArrayDeque<>();
        st.push(1);
        vis[1] = true;
        int cnt = 1;
        while (!st.isEmpty()) {
            int u = st.pop();
            for (int v : adj.get(u)) if (!vis[v]) { vis[v] = true; cnt++; st.push(v); }
        }
        return cnt == n;
    }

    static int[] brute(int[][] edges) {
        int n = edges.length;
        for (int i = n - 1; i >= 0; i--) if (isTree(edges, i, n)) return edges[i];
        return new int[0];
    }

    static void check(int[][] edges, int[] exp) {
        int[] got = new Solution().findRedundantConnection(edges);
        if (!Arrays.equals(got, exp)) throw new AssertionError(Arrays.deepToString(edges) + " expected " + Arrays.toString(exp) + " got " + Arrays.toString(got));
    }

    public static void main(String[] args) {
        check(new int[][]{{1, 2}, {1, 3}, {2, 3}}, new int[]{2, 3});
        check(new int[][]{{1, 2}, {2, 3}, {3, 4}, {1, 4}, {1, 5}}, new int[]{1, 4});
        check(new int[][]{{1, 2}, {2, 3}, {3, 1}}, new int[]{3, 1});
        check(new int[][]{{3, 4}, {1, 2}, {2, 4}, {3, 5}, {2, 5}}, new int[]{2, 5});
        check(new int[][]{{1, 4}, {3, 4}, {1, 3}, {1, 2}, {4, 5}}, new int[]{1, 3});
        Random rnd = new Random(5);
        for (int t = 0; t < 200; t++) {
            int n = 3 + rnd.nextInt(8);
            List<int[]> es = new ArrayList<>();
            Set<Long> seen = new HashSet<>();
            for (int v = 2; v <= n; v++) {
                int u = 1 + rnd.nextInt(v - 1);
                es.add(new int[]{u, v});
                seen.add((long) Math.min(u, v) * 100 + Math.max(u, v));
            }
            while (true) {
                int u = 1 + rnd.nextInt(n), v = 1 + rnd.nextInt(n);
                if (u == v) continue;
                long key = (long) Math.min(u, v) * 100 + Math.max(u, v);
                if (seen.contains(key)) continue;
                es.add(new int[]{u, v});
                break;
            }
            Collections.shuffle(es, rnd);
            int[][] edges = es.toArray(new int[0][]);
            check(edges, brute(edges));
        }
        System.out.println("All tests passed");
    }
}
