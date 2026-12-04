import java.util.*;

public class SolutionTest {
    static char[][] g(String... rows) {
        char[][] a = new char[rows.length][];
        for (int i = 0; i < rows.length; i++) a[i] = rows[i].toCharArray();
        return a;
    }

    static int brute(char[][] a) {
        int m = a.length, n = a[0].length, best = 0;
        for (int r1 = 0; r1 < m; r1++) for (int c1 = 0; c1 < n; c1++)
            for (int r2 = r1; r2 < m; r2++) for (int c2 = c1; c2 < n; c2++) {
                boolean ok = true;
                for (int i = r1; i <= r2 && ok; i++) for (int j = c1; j <= c2; j++) if (a[i][j] != '1') { ok = false; break; }
                if (ok) best = Math.max(best, (r2 - r1 + 1) * (c2 - c1 + 1));
            }
        return best;
    }

    static void check(char[][] a, int exp) {
        int got = new Solution().maximalRectangle(a);
        if (got != exp) throw new AssertionError(Arrays.deepToString(a) + " expected " + exp + " got " + got);
    }

    public static void main(String[] args) {
        check(g("10100", "10111", "11111", "10010"), 6);
        check(g("0"), 0);
        check(g("1"), 1);
        check(g("111", "111"), 6);
        check(g("000", "000"), 0);
        check(g("1", "1", "1", "0", "1"), 3);
        check(g("10101"), 1);
        char[][] big = new char[200][200];
        for (char[] row : big) Arrays.fill(row, '1');
        check(big, 40000);
        Random rnd = new Random(5);
        for (int t = 0; t < 200; t++) {
            int m = 1 + rnd.nextInt(6), n = 1 + rnd.nextInt(6);
            char[][] a = new char[m][n];
            for (int i = 0; i < m; i++) for (int j = 0; j < n; j++) a[i][j] = rnd.nextInt(4) == 0 ? '0' : '1';
            check(a, brute(a));
        }
        System.out.println("all tests passed");
    }
}
