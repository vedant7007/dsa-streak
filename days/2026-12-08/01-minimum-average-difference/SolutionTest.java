import java.util.*;

public class SolutionTest {
    static int brute(int[] a) {
        int n = a.length, best = -1;
        long bd = Long.MAX_VALUE;
        for (int i = 0; i < n; i++) {
            long s1 = 0, s2 = 0;
            for (int j = 0; j <= i; j++) s1 += a[j];
            for (int j = i + 1; j < n; j++) s2 += a[j];
            long r = i == n - 1 ? 0 : s2 / (n - i - 1);
            long d = Math.abs(s1 / (i + 1) - r);
            if (d < bd) { bd = d; best = i; }
        }
        return best;
    }

    static void check(int[] a, int exp) {
        int got = new Solution().minimumAverageDifference(a);
        if (got != exp) throw new AssertionError(Arrays.toString(a) + " expected " + exp + " got " + got);
    }

    public static void main(String[] args) {
        check(new int[]{2, 5, 3, 9, 5, 3}, 3);
        check(new int[]{0}, 0);
        check(new int[]{5}, 0);
        check(new int[]{4, 4, 4, 4}, 0);
        check(new int[]{0, 0, 0, 0, 0}, 0);
        check(new int[]{1, 0}, 1);
        int[] big = new int[100000];
        Arrays.fill(big, 100000);
        check(big, 0);
        Random rnd = new Random(7);
        for (int t = 0; t < 200; t++) {
            int n = 1 + rnd.nextInt(10);
            int[] a = new int[n];
            for (int i = 0; i < n; i++) a[i] = rnd.nextInt(20);
            check(a, brute(a));
        }
        System.out.println("All tests passed");
    }
}
