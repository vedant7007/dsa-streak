import java.util.*;

public class SolutionTest {
    static void check(int[][] c, int exp) {
        int[][] copy = new int[c.length][];
        for (int i = 0; i < c.length; i++) copy[i] = c[i].clone();
        int got = new Solution().scheduleCourse(copy);
        if (got != exp) throw new AssertionError(Arrays.deepToString(c) + " expected " + exp + " got " + got);
    }
    static int brute(int[][] c) {
        int n = c.length, best = 0;
        for (int mask = 0; mask < (1 << n); mask++) {
            List<int[]> pick = new ArrayList<>();
            for (int i = 0; i < n; i++) if ((mask >> i & 1) == 1) pick.add(c[i]);
            pick.sort((a, b) -> a[1] - b[1]);
            int t = 0;
            boolean ok = true;
            for (int[] p : pick) { t += p[0]; if (t > p[1]) { ok = false; break; } }
            if (ok) best = Math.max(best, pick.size());
        }
        return best;
    }
    public static void main(String[] args) {
        check(new int[][]{{100,200},{200,1300},{1000,1250},{2000,3200}}, 3);
        check(new int[][]{{1,2}}, 1);
        check(new int[][]{{3,2},{4,3}}, 0);
        check(new int[][]{{5,5}}, 1);
        check(new int[][]{{2,2},{2,2},{2,2}}, 1);
        check(new int[][]{{5,5},{4,6},{2,6}}, 2);
        check(new int[][]{{1,10000},{1,10000},{1,10000}}, 3);
        int[][] big = new int[10000][];
        for (int i = 0; i < 10000; i++) big[i] = new int[]{1, 10000};
        check(big, 10000);
        Random r = new Random(630);
        for (int t = 0; t < 300; t++) {
            int n = 1 + r.nextInt(9);
            int[][] c = new int[n][];
            for (int i = 0; i < n; i++) c[i] = new int[]{1 + r.nextInt(8), 1 + r.nextInt(20)};
            check(c, brute(c));
        }
        System.out.println("all tests passed");
    }
}
