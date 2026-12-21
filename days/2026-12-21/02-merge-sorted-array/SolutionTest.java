import java.util.*;

public class SolutionTest {
    static void check(int[] a, int m, int[] b, int n, int[] exp) {
        int[] arr = a.clone();
        new Solution().merge(arr, m, b.clone(), n);
        if (!Arrays.equals(arr, exp)) throw new AssertionError(Arrays.toString(a) + " m=" + m + " " + Arrays.toString(b) + " expected " + Arrays.toString(exp) + " got " + Arrays.toString(arr));
    }
    public static void main(String[] args) {
        check(new int[]{1, 2, 3, 0, 0, 0}, 3, new int[]{2, 5, 6}, 3, new int[]{1, 2, 2, 3, 5, 6});
        check(new int[]{1}, 1, new int[]{}, 0, new int[]{1});
        check(new int[]{0}, 0, new int[]{1}, 1, new int[]{1});
        check(new int[]{4, 5, 6, 0, 0, 0}, 3, new int[]{1, 2, 3}, 3, new int[]{1, 2, 3, 4, 5, 6});
        check(new int[]{2, 2, 0, 0}, 2, new int[]{2, 2}, 2, new int[]{2, 2, 2, 2});
        check(new int[]{-5, 0, 0, 0}, 1, new int[]{-1000000000, -5, 1000000000}, 3, new int[]{-1000000000, -5, -5, 1000000000});
        Random r = new Random(88);
        for (int t = 0; t < 200; t++) {
            int m = r.nextInt(8), n = r.nextInt(8);
            if (m + n == 0) n = 1;
            int[] a = new int[m + n], b = new int[n];
            for (int i = 0; i < m; i++) a[i] = r.nextInt(21) - 10;
            for (int i = 0; i < n; i++) b[i] = r.nextInt(21) - 10;
            Arrays.sort(a, 0, m);
            Arrays.sort(b);
            int[] exp = new int[m + n];
            System.arraycopy(a, 0, exp, 0, m);
            System.arraycopy(b, 0, exp, m, n);
            Arrays.sort(exp);
            check(a, m, b, n, exp);
        }
        System.out.println("all tests passed");
    }
}
