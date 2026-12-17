import java.util.*;

public class SolutionTest {
    static double[] brute(int[] a, int k) {
        double[] res = new double[a.length - k + 1];
        for (int i = 0; i + k <= a.length; i++) {
            long[] w = new long[k];
            for (int j = 0; j < k; j++) w[j] = a[i + j];
            Arrays.sort(w);
            res[i] = k % 2 == 1 ? w[k / 2] : (w[k / 2 - 1] + w[k / 2]) / 2.0;
        }
        return res;
    }
    static void check(int[] a, int k, double[] exp) {
        double[] got = new Solution().medianSlidingWindow(a.clone(), k);
        boolean ok = got.length == exp.length;
        for (int i = 0; ok && i < got.length; i++) if (Math.abs(got[i] - exp[i]) > 1e-5) ok = false;
        if (!ok) throw new AssertionError("nums=" + Arrays.toString(a) + " k=" + k + " expected " + Arrays.toString(exp) + " got " + Arrays.toString(got));
    }
    public static void main(String[] args) {
        check(new int[]{1, 3, -1, -3, 5, 3, 6, 7}, 3, new double[]{1, -1, -1, 3, 5, 6});
        check(new int[]{1, 2, 3, 4, 2, 3, 1, 4, 2}, 3, new double[]{2, 3, 3, 3, 2, 3, 2});
        check(new int[]{5}, 1, new double[]{5});
        check(new int[]{4, 4, 4, 4}, 2, new double[]{4, 4, 4});
        check(new int[]{Integer.MAX_VALUE, Integer.MAX_VALUE}, 2, new double[]{2147483647.0});
        check(new int[]{Integer.MIN_VALUE, Integer.MAX_VALUE}, 2, new double[]{-0.5});
        check(new int[]{1, 2, 3, 4}, 4, new double[]{2.5});
        Random r0 = new Random(1);
        int[] big = new int[20000];
        for (int i = 0; i < big.length; i++) big[i] = r0.nextInt();
        check(big, 500, brute(big, 500));
        int[] mid = new int[3000];
        for (int i = 0; i < mid.length; i++) mid[i] = r0.nextInt();
        check(mid, 50, brute(mid, 50));
        Random rnd = new Random(480);
        for (int t = 0; t < 200; t++) {
            int n = 1 + rnd.nextInt(10);
            int k = 1 + rnd.nextInt(n);
            int[] a = new int[n];
            for (int i = 0; i < n; i++) a[i] = rnd.nextInt(11) - 5;
            check(a, k, brute(a, k));
        }
        System.out.println("all tests ok");
    }
}
