import java.util.*;

public class SolutionTest {
    static void check(int[] a, int[] exp) {
        int[] got = Support.toArray(new Solution().sortList(Support.build(a)));
        if (!Arrays.equals(got, exp)) throw new AssertionError(Arrays.toString(a) + " expected " + Arrays.toString(exp) + " got " + Arrays.toString(got));
    }
    static int[] sorted(int[] a) {
        int[] b = a.clone();
        Arrays.sort(b);
        return b;
    }
    public static void main(String[] args) {
        check(new int[]{4, 2, 1, 3}, new int[]{1, 2, 3, 4});
        check(new int[]{-1, 5, 3, 4, 0}, new int[]{-1, 0, 3, 4, 5});
        check(new int[]{}, new int[]{});
        check(new int[]{7}, new int[]{7});
        check(new int[]{2, 1}, new int[]{1, 2});
        check(new int[]{3, 3, 1, 1, 2, 2}, new int[]{1, 1, 2, 2, 3, 3});
        check(new int[]{-100000, 100000, 0}, new int[]{-100000, 0, 100000});
        int[] big = new int[50000];
        for (int i = 0; i < big.length; i++) big[i] = 50000 - i;
        check(big, sorted(big));
        Random r = new Random(1227);
        for (int t = 0; t < 200; t++) {
            int n = r.nextInt(15);
            int[] a = new int[n];
            for (int i = 0; i < n; i++) a[i] = r.nextInt(21) - 10;
            check(a, sorted(a));
        }
        System.out.println("all tests passed");
    }
}
