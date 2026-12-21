import java.util.*;

public class SolutionTest {
    static int[][] brute(int[][] a, int[][] b) {
        List<int[]> res = new ArrayList<>();
        for (int[] x : a) for (int[] y : b) {
            int l = Math.max(x[0], y[0]), r = Math.min(x[1], y[1]);
            if (l <= r) res.add(new int[]{l, r});
        }
        res.sort((p, q) -> p[0] - q[0]);
        return res.toArray(new int[0][]);
    }
    static void check(int[][] a, int[][] b, int[][] exp) {
        int[][] got = new Solution().intervalIntersection(a, b);
        if (!Arrays.deepEquals(got, exp)) throw new AssertionError(Arrays.deepToString(a) + " " + Arrays.deepToString(b) + " expected " + Arrays.deepToString(exp) + " got " + Arrays.deepToString(got));
    }
    static int[][] gen(Random r) {
        int k = r.nextInt(5);
        List<int[]> list = new ArrayList<>();
        int cur = r.nextInt(3);
        for (int i = 0; i < k; i++) {
            int s = cur, e = s + 1 + r.nextInt(4);
            list.add(new int[]{s, e});
            cur = e + 1 + r.nextInt(3);
        }
        return list.toArray(new int[0][]);
    }
    public static void main(String[] args) {
        check(new int[][]{{0, 2}, {5, 10}, {13, 23}, {24, 25}}, new int[][]{{1, 5}, {8, 12}, {15, 24}, {25, 26}},
              new int[][]{{1, 2}, {5, 5}, {8, 10}, {15, 23}, {24, 24}, {25, 25}});
        check(new int[][]{{1, 3}, {5, 9}}, new int[][]{}, new int[][]{});
        check(new int[][]{}, new int[][]{{1, 2}}, new int[][]{});
        check(new int[][]{{1, 7}}, new int[][]{{3, 10}}, new int[][]{{3, 7}});
        check(new int[][]{{1, 2}}, new int[][]{{3, 4}}, new int[][]{});
        check(new int[][]{{0, 1000000000}}, new int[][]{{0, 1}, {3, 5}, {999999999, 1000000000}}, new int[][]{{0, 1}, {3, 5}, {999999999, 1000000000}});
        Random r = new Random(986);
        for (int t = 0; t < 200; t++) {
            int[][] a = gen(r), b = gen(r);
            check(a, b, brute(a, b));
        }
        System.out.println("all tests passed");
    }
}
