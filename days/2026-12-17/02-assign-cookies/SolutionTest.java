import java.util.*;

public class SolutionTest {
    static int best;
    static void go(int[] g, int[] s, int i, boolean[] used, int cnt) {
        if (i == g.length) { best = Math.max(best, cnt); return; }
        go(g, s, i + 1, used, cnt);
        for (int j = 0; j < s.length; j++) {
            if (!used[j] && s[j] >= g[i]) { used[j] = true; go(g, s, i + 1, used, cnt + 1); used[j] = false; }
        }
    }
    static int brute(int[] g, int[] s) { best = 0; go(g, s, 0, new boolean[s.length], 0); return best; }
    static void check(int[] g, int[] s, int exp) {
        int got = new Solution().findContentChildren(g.clone(), s.clone());
        if (got != exp) throw new AssertionError("g=" + Arrays.toString(g) + " s=" + Arrays.toString(s) + " expected " + exp + " got " + got);
    }
    public static void main(String[] args) {
        check(new int[]{1, 2, 3}, new int[]{1, 1}, 1);
        check(new int[]{1, 2}, new int[]{1, 2, 3}, 2);
        check(new int[]{5}, new int[]{}, 0);
        check(new int[]{3, 3, 3}, new int[]{3, 3}, 2);
        check(new int[]{10, 9, 8, 7}, new int[]{5, 6, 7, 8}, 2);
        check(new int[]{Integer.MAX_VALUE, 1}, new int[]{Integer.MAX_VALUE}, 1);
        int[] g = new int[30000], s = new int[30000];
        for (int i = 0; i < 30000; i++) { g[i] = i + 1; s[i] = 30000 - i; }
        check(g, s, 30000);
        Random rnd = new Random(455);
        for (int t = 0; t < 200; t++) {
            int[] a = new int[1 + rnd.nextInt(5)], b = new int[rnd.nextInt(6)];
            for (int i = 0; i < a.length; i++) a[i] = 1 + rnd.nextInt(6);
            for (int i = 0; i < b.length; i++) b[i] = 1 + rnd.nextInt(6);
            check(a, b, brute(a, b));
        }
        System.out.println("all tests ok");
    }
}
