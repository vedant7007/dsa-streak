import java.util.*;

public class SolutionTest {
    static int brute(int[][] p) {
        int n = p.length;
        if (n <= 2) return n;
        int best = 2;
        for (int i = 0; i < n; i++)
            for (int j = i + 1; j < n; j++) {
                int c = 0;
                for (int k = 0; k < n; k++) {
                    long cross = (long) (p[j][0] - p[i][0]) * (p[k][1] - p[i][1]) - (long) (p[j][1] - p[i][1]) * (p[k][0] - p[i][0]);
                    if (cross == 0) c++;
                }
                best = Math.max(best, c);
            }
        return best;
    }

    static void check(int[][] p, int exp) {
        int got = new Solution().maxPoints(p);
        if (got != exp) throw new AssertionError(Arrays.deepToString(p) + " expected " + exp + " got " + got);
    }

    public static void main(String[] args) {
        check(new int[][]{{1, 1}, {2, 2}, {3, 3}}, 3);
        check(new int[][]{{1, 1}, {3, 2}, {5, 3}, {4, 1}, {2, 3}, {1, 4}}, 4);
        check(new int[][]{{0, 0}}, 1);
        check(new int[][]{{0, 0}, {5, -7}}, 2);
        check(new int[][]{{2, 1}, {2, 5}, {2, -3}, {0, 0}}, 3);
        check(new int[][]{{1, 4}, {-3, 4}, {9, 4}, {0, 0}}, 3);
        check(new int[][]{{-10000, -10000}, {10000, 10000}, {0, 0}, {10000, -10000}}, 3);
        check(new int[][]{{-10000, 10000}, {10000, -9999}, {0, 1}}, 2);
        check(new int[][]{{0, 0}, {9999, 9998}, {10000, 9999}}, 2);
        int[][] diag = new int[300][];
        for (int i = 0; i < 300; i++) diag[i] = new int[]{i * 33 - 5000, -i * 33 + 5000};
        check(diag, 300);
        Random rnd = new Random(149);
        for (int t = 0; t < 200; t++) {
            int n = 1 + rnd.nextInt(12);
            Set<String> seen = new HashSet<>();
            List<int[]> pts = new ArrayList<>();
            int range = rnd.nextBoolean() ? 3 : 10000;
            while (pts.size() < n) {
                int x = rnd.nextInt(2 * range + 1) - range, y = rnd.nextInt(2 * range + 1) - range;
                if (seen.add(x + "," + y)) pts.add(new int[]{x, y});
                if (seen.size() >= (2 * range + 1) * (2 * range + 1)) break;
            }
            int[][] p = pts.toArray(new int[0][]);
            check(p, brute(p));
        }
        System.out.println("All tests passed");
    }
}
