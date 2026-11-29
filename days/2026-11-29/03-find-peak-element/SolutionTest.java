import java.util.*;

public class SolutionTest {
    static void check(int[] a) {
        int i = new Solution().findPeakElement(a);
        int n = a.length;
        boolean ok = i >= 0 && i < n && (i == 0 || a[i] > a[i - 1]) && (i == n - 1 || a[i] > a[i + 1]);
        if (!ok) throw new AssertionError("nums=" + Arrays.toString(a) + " got index " + i + " which is not a peak");
    }

    static void exact(int[] a, int exp) {
        int got = new Solution().findPeakElement(a);
        if (got != exp) throw new AssertionError("nums=" + Arrays.toString(a) + " expected " + exp + " got " + got);
    }

    public static void main(String[] args) {
        exact(new int[]{1, 2, 3, 1}, 2);
        check(new int[]{1, 2, 1, 3, 5, 6, 4});
        exact(new int[]{7}, 0);
        exact(new int[]{1, 2}, 1);
        exact(new int[]{2, 1}, 0);
        exact(new int[]{Integer.MIN_VALUE, Integer.MAX_VALUE}, 1);
        int[] inc = new int[1000];
        for (int i = 0; i < 1000; i++) inc[i] = i;
        exact(inc, 999);
        int[] dec = new int[1000];
        for (int i = 0; i < 1000; i++) dec[i] = -i;
        exact(dec, 0);
        Random r = new Random(11);
        for (int t = 0; t < 200; t++) {
            int[] a = new int[1 + r.nextInt(12)];
            a[0] = r.nextInt(21) - 10;
            for (int i = 1; i < a.length; i++) {
                int x;
                do x = r.nextInt(21) - 10; while (x == a[i - 1]);
                a[i] = x;
            }
            check(a);
        }
        System.out.println("all tests passed");
    }
}
