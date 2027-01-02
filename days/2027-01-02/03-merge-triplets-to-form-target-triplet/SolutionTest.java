import java.util.*;

public class SolutionTest {
    static boolean brute(int[][] t, int[] tg) {
        int n = t.length;
        for (int mask = 1; mask < (1 << n); mask++) {
            int[] m = new int[3];
            for (int i = 0; i < n; i++)
                if ((mask >> i & 1) == 1)
                    for (int k = 0; k < 3; k++) m[k] = Math.max(m[k], t[i][k]);
            if (Arrays.equals(m, tg)) return true;
        }
        return false;
    }

    static void check(int[][] t, int[] tg, boolean exp) {
        boolean got = new Solution().mergeTriplets(t, tg);
        if (got != exp) throw new AssertionError("triplets=" + Arrays.deepToString(t) + " target=" + Arrays.toString(tg) + " expected " + exp + " got " + got);
    }

    public static void main(String[] args) {
        check(new int[][]{{2, 5, 3}, {1, 8, 4}, {1, 7, 5}}, new int[]{2, 7, 5}, true);
        check(new int[][]{{3, 4, 5}, {4, 5, 6}}, new int[]{3, 2, 5}, false);
        check(new int[][]{{2, 5, 3}, {2, 3, 4}, {1, 2, 5}, {5, 2, 3}}, new int[]{5, 5, 5}, true);
        check(new int[][]{{1, 1, 1}}, new int[]{1, 1, 1}, true);
        check(new int[][]{{1, 1, 1}}, new int[]{1, 1, 2}, false);
        check(new int[][]{{5, 1, 1}, {1, 5, 1}, {1, 1, 6}}, new int[]{5, 5, 5}, false);
        check(new int[][]{{1000, 1, 1}, {1, 1000, 1}, {1, 1, 1000}, {1000, 1000, 1000}}, new int[]{1000, 1000, 1000}, true);
        int[][] big = new int[100000][];
        for (int i = 0; i < big.length; i++) big[i] = new int[]{1, 1, 1};
        big[99999] = new int[]{3, 3, 3};
        check(big, new int[]{3, 3, 3}, true);
        check(big, new int[]{2, 2, 2}, false);
        Random rnd = new Random(1899);
        for (int it = 0; it < 200; it++) {
            int n = 1 + rnd.nextInt(8);
            int[][] t = new int[n][3];
            for (int[] r : t) for (int k = 0; k < 3; k++) r[k] = 1 + rnd.nextInt(4);
            int[] tg = {1 + rnd.nextInt(4), 1 + rnd.nextInt(4), 1 + rnd.nextInt(4)};
            check(t, tg, brute(t, tg));
        }
        System.out.println("all tests ok");
    }
}
