import java.util.*;

public class SolutionTest {
    static void check(int[] a, int exp) {
        int got = new Solution().minLights(a.clone());
        if (got != exp) throw new AssertionError(Arrays.toString(a) + " expected " + exp + " got " + got);
    }
    static int brute(int[] a) {
        int n = a.length, best = Integer.MAX_VALUE;
        for (int mask = 0; mask < (1 << n); mask++) {
            boolean[] v = new boolean[n];
            for (int i = 0; i < n; i++) {
                if (a[i] > 0) for (int j = Math.max(0, i - a[i]); j <= Math.min(n - 1, i + a[i]); j++) v[j] = true;
                if ((mask >> i & 1) == 1) for (int j = Math.max(0, i - 1); j <= Math.min(n - 1, i + 1); j++) v[j] = true;
            }
            boolean ok = true;
            for (boolean b : v) ok &= b;
            if (ok) best = Math.min(best, Integer.bitCount(mask));
        }
        return best;
    }
    public static void main(String[] args) {
        check(new int[]{0,0,0,0}, 2);
        check(new int[]{0,0,0,2,0}, 1);
        check(new int[]{0}, 1);
        check(new int[]{1}, 0);
        check(new int[]{0,0}, 1);
        check(new int[]{0,0,0}, 1);
        check(new int[]{5,0,0,0,0}, 0);
        check(new int[]{0,0,0,0,0,0,0}, 3);
        int[] big = new int[100000];
        check(big, 33334);
        Random r = new Random(1228);
        for (int t = 0; t < 300; t++) {
            int n = 1 + r.nextInt(10);
            int[] a = new int[n];
            for (int i = 0; i < n; i++) a[i] = r.nextInt(3) == 0 ? r.nextInt(n + 1) : 0;
            check(a, brute(a));
        }
        System.out.println("all tests passed");
    }
}
