import java.util.*;

public class SolutionTest {
    static int dp(int target, int startFuel, int[][] st) {
        int n = st.length;
        long[] f = new long[n + 1];
        f[0] = startFuel;
        for (int i = 0; i < n; i++)
            for (int k = i; k >= 0; k--)
                if (f[k] >= st[i][0]) f[k + 1] = Math.max(f[k + 1], f[k] + st[i][1]);
        for (int k = 0; k <= n; k++) if (f[k] >= target) return k;
        return -1;
    }

    static void check(int target, int fuel, int[][] st, int exp) {
        int got = new Solution().minRefuelStops(target, fuel, st);
        if (got != exp) throw new AssertionError("target " + target + " fuel " + fuel + " stations " + Arrays.deepToString(st) + " expected " + exp + " got " + got);
    }

    public static void main(String[] args) {
        check(1, 1, new int[][]{}, 0);
        check(100, 1, new int[][]{{10, 100}}, -1);
        check(100, 10, new int[][]{{10, 60}, {20, 30}, {30, 30}, {60, 40}}, 2);
        check(100, 50, new int[][]{{50, 50}}, 1);
        check(100, 100, new int[][]{{10, 1}, {20, 1}}, 0);
        check(1000000000, 1, new int[][]{{1, 999999999}}, 1);
        int[][] many = new int[500][];
        for (int i = 0; i < 500; i++) many[i] = new int[]{i + 1, 999999999};
        check(1000000000, 1, many, 1);
        check(1000000000, 2, new int[][]{{2, 499999999}, {3, 499999999}, {4, 1}}, 2);
        check(10, 2, new int[][]{{1, 1}, {2, 1}, {4, 1}, {5, 1}}, -1);
        Random r = new Random(13);
        for (int t = 0; t < 200; t++) {
            int target = 2 + r.nextInt(60);
            int n = r.nextInt(8);
            TreeSet<Integer> pos = new TreeSet<>();
            while (pos.size() < Math.min(n, target - 1)) pos.add(1 + r.nextInt(target - 1));
            int[][] st = new int[pos.size()][];
            int k = 0;
            for (int p : pos) st[k++] = new int[]{p, 1 + r.nextInt(20)};
            int fuel = 1 + r.nextInt(25);
            check(target, fuel, st, dp(target, fuel, st));
        }
        System.out.println("all tests passed");
    }
}
