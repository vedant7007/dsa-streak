import java.util.*;

public class SolutionTest {
    static int brute(int[][] p) {
        int n = p.length, best = n;
        for (int mask = 1; mask < (1 << n); mask++) {
            int k = Integer.bitCount(mask);
            if (k >= best) continue;
            List<Integer> xs = new ArrayList<>();
            for (int i = 0; i < n; i++) if ((mask >> i & 1) == 1) xs.add(p[i][1]);
            boolean ok = true;
            for (int[] b : p) {
                boolean hit = false;
                for (int x : xs) if (b[0] <= x && x <= b[1]) { hit = true; break; }
                if (!hit) { ok = false; break; }
            }
            if (ok) best = k;
        }
        return best;
    }

    static int[][] copy(int[][] p) {
        int[][] c = new int[p.length][];
        for (int i = 0; i < p.length; i++) c[i] = p[i].clone();
        return c;
    }

    static void check(int[][] p, int exp) {
        int got = new Solution().findMinArrowShots(copy(p));
        if (got != exp) throw new AssertionError(Arrays.deepToString(p) + " expected " + exp + " got " + got);
    }

    public static void main(String[] args) {
        check(new int[][]{{10, 16}, {2, 8}, {1, 6}, {7, 12}}, 2);
        check(new int[][]{{1, 2}, {3, 4}, {5, 6}, {7, 8}}, 4);
        check(new int[][]{{1, 2}, {2, 3}, {3, 4}, {4, 5}}, 2);
        check(new int[][]{{1, 5}}, 1);
        check(new int[][]{{-2147483648, 2147483647}, {0, 1}}, 1);
        check(new int[][]{{-2147483648, -2147483647}, {2147483646, 2147483647}}, 2);
        check(new int[][]{{1, 10}, {1, 10}, {1, 10}}, 1);
        check(new int[][]{{-5, -1}, {-3, 0}, {1, 4}}, 2);
        Random rnd = new Random(5);
        for (int t = 0; t < 200; t++) {
            int n = 1 + rnd.nextInt(8);
            int[][] p = new int[n][2];
            for (int i = 0; i < n; i++) {
                int a = rnd.nextInt(21) - 10, b = a + 1 + rnd.nextInt(6);
                p[i][0] = a; p[i][1] = b;
            }
            check(p, brute(p));
        }
        System.out.println("All tests passed");
    }
}
