import java.util.*;

public class SolutionTest {
    static int[] par;
    static int find(int x) {
        while (par[x] != x) x = par[x] = par[par[x]];
        return x;
    }
    static int brute(int[][] p) {
        int n = p.length;
        List<int[]> edges = new ArrayList<>();
        for (int i = 0; i < n; i++)
            for (int j = i + 1; j < n; j++)
                edges.add(new int[]{Math.abs(p[i][0] - p[j][0]) + Math.abs(p[i][1] - p[j][1]), i, j});
        edges.sort((a, b) -> a[0] - b[0]);
        par = new int[n];
        for (int i = 0; i < n; i++) par[i] = i;
        int total = 0;
        for (int[] e : edges) {
            int a = find(e[1]), b = find(e[2]);
            if (a != b) {
                par[a] = b;
                total += e[0];
            }
        }
        return total;
    }
    static void check(int[][] p, int exp) {
        int got = new Solution().minCostConnectPoints(p);
        if (got != exp) throw new AssertionError("points=" + Arrays.deepToString(p) + " expected " + exp + " got " + got);
    }
    public static void main(String[] args) {
        check(new int[][]{{0, 0}, {2, 2}, {3, 10}, {5, 2}, {7, 0}}, 20);
        check(new int[][]{{3, 12}, {-2, 5}, {-4, 1}}, 18);
        check(new int[][]{{0, 0}}, 0);
        check(new int[][]{{0, 0}, {1, 1}}, 2);
        check(new int[][]{{-1000000, -1000000}, {1000000, 1000000}}, 4000000);
        check(new int[][]{{0, 0}, {0, 1}, {0, 2}, {0, 3}}, 3);
        Random rnd = new Random(42);
        for (int t = 0; t < 200; t++) {
            int n = 1 + rnd.nextInt(10);
            Set<String> seen = new HashSet<>();
            int[][] p = new int[n][];
            int i = 0;
            while (i < n) {
                int x = rnd.nextInt(21) - 10, y = rnd.nextInt(21) - 10;
                if (seen.add(x + "," + y)) p[i++] = new int[]{x, y};
            }
            check(p, brute(p));
        }
        System.out.println("all tests passed");
    }
}
