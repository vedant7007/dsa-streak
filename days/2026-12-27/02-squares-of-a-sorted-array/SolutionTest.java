import java.util.*;

public class SolutionTest {
    static int[] brute(int[] a) {
        int[] b = new int[a.length];
        for (int i = 0; i < a.length; i++) b[i] = a[i] * a[i];
        Arrays.sort(b);
        return b;
    }
    static void check(int[] a, int[] exp) {
        int[] got = new Solution().sortedSquares(a.clone());
        if (!Arrays.equals(got, exp)) throw new AssertionError(Arrays.toString(a) + " expected " + Arrays.toString(exp) + " got " + Arrays.toString(got));
    }
    public static void main(String[] args) {
        check(new int[]{-4, -1, 0, 3, 10}, new int[]{0, 1, 9, 16, 100});
        check(new int[]{-7, -3, 2, 3, 11}, new int[]{4, 9, 9, 49, 121});
        check(new int[]{5}, new int[]{25});
        check(new int[]{-5}, new int[]{25});
        check(new int[]{-3, -2, -1}, new int[]{1, 4, 9});
        check(new int[]{-2, -2, 2, 2}, new int[]{4, 4, 4, 4});
        check(new int[]{-10000, 10000}, new int[]{100000000, 100000000});
        int[] big = new int[10000];
        for (int i = 0; i < big.length; i++) big[i] = -10000 + 2 * i;
        check(big, brute(big));
        Random r = new Random(1227);
        for (int t = 0; t < 200; t++) {
            int n = 1 + r.nextInt(12);
            int[] a = new int[n];
            for (int i = 0; i < n; i++) a[i] = r.nextInt(41) - 20;
            Arrays.sort(a);
            check(a, brute(a));
        }
        System.out.println("all tests passed");
    }
}
