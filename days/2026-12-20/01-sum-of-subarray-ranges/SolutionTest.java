import java.util.*;

public class SolutionTest {
    static long brute(int[] a) {
        long s = 0;
        for (int i = 0; i < a.length; i++) {
            int mx = a[i], mn = a[i];
            for (int j = i; j < a.length; j++) {
                mx = Math.max(mx, a[j]); mn = Math.min(mn, a[j]);
                s += (long) mx - mn;
            }
        }
        return s;
    }
    static void check(int[] a, long exp) {
        long got = new Solution().subArrayRanges(a);
        if (got != exp) throw new AssertionError(Arrays.toString(a) + " expected " + exp + " got " + got);
    }
    public static void main(String[] args) {
        check(new int[]{1, 2, 3}, 4);
        check(new int[]{1, 3, 3}, 4);
        check(new int[]{4, -2, -3, 4, 1}, 59);
        check(new int[]{7}, 0);
        check(new int[]{5, 5, 5, 5}, 0);
        check(new int[]{-1000000000, 1000000000}, 2000000000L);
        int[] big = new int[1000];
        for (int i = 0; i < 1000; i++) big[i] = (i % 2 == 0) ? 1000000000 : -1000000000;
        check(big, brute(big));
        Random r = new Random(7);
        for (int t = 0; t < 200; t++) {
            int[] a = new int[1 + r.nextInt(10)];
            for (int i = 0; i < a.length; i++) a[i] = r.nextInt(11) - 5;
            check(a, brute(a));
        }
        System.out.println("all tests passed");
    }
}
