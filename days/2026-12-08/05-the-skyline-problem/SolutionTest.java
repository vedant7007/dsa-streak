import java.util.*;

public class SolutionTest {
    static List<List<Integer>> brute(int[][] b) {
        TreeSet<Integer> xs = new TreeSet<>();
        for (int[] t : b) { xs.add(t[0]); xs.add(t[1]); }
        List<List<Integer>> res = new ArrayList<>();
        int prev = 0;
        for (int x : xs) {
            int h = 0;
            for (int[] t : b) if (t[0] <= x && x < t[1]) h = Math.max(h, t[2]);
            if (h != prev) { res.add(Arrays.asList(x, h)); prev = h; }
        }
        return res;
    }

    static List<List<Integer>> pts(int[][] p) {
        List<List<Integer>> res = new ArrayList<>();
        for (int[] q : p) res.add(Arrays.asList(q[0], q[1]));
        return res;
    }

    static void check(int[][] b, List<List<Integer>> exp) {
        List<List<Integer>> got = new Solution().getSkyline(b);
        if (!got.equals(exp)) throw new AssertionError(Arrays.deepToString(b) + " expected " + exp + " got " + got);
    }

    public static void main(String[] args) {
        check(new int[][]{{2, 9, 10}, {3, 7, 15}, {5, 12, 12}, {15, 20, 10}, {19, 24, 8}},
              pts(new int[][]{{2, 10}, {3, 15}, {7, 12}, {12, 0}, {15, 10}, {20, 8}, {24, 0}}));
        check(new int[][]{{0, 2, 3}, {2, 5, 3}}, pts(new int[][]{{0, 3}, {5, 0}}));
        check(new int[][]{{1, 5, 4}}, pts(new int[][]{{1, 4}, {5, 0}}));
        check(new int[][]{{1, 5, 4}, {1, 5, 4}}, pts(new int[][]{{1, 4}, {5, 0}}));
        check(new int[][]{{1, 2, 1}, {1, 2, 2}, {1, 2, 3}}, pts(new int[][]{{1, 3}, {2, 0}}));
        check(new int[][]{{0, 2147483647, 2147483647}}, pts(new int[][]{{0, 2147483647}, {2147483647, 0}}));
        check(new int[][]{{1, 2, 1}, {3, 4, 1}}, pts(new int[][]{{1, 1}, {2, 0}, {3, 1}, {4, 0}}));
        Random rnd = new Random(9);
        for (int t = 0; t < 200; t++) {
            int n = 1 + rnd.nextInt(6);
            int[][] b = new int[n][];
            for (int i = 0; i < n; i++) {
                int l = rnd.nextInt(10);
                b[i] = new int[]{l, l + 1 + rnd.nextInt(6), 1 + rnd.nextInt(5)};
            }
            Arrays.sort(b, (p, q) -> p[0] - q[0]);
            check(b, brute(b));
        }
        System.out.println("All tests passed");
    }
}
