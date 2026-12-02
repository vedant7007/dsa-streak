import java.util.*;

public class SolutionTest {
    static void check(int[] a, int[] exp) {
        int[] in = a.clone();
        new Solution().sortColors(a);
        if (!Arrays.equals(a, exp)) throw new AssertionError("input " + Arrays.toString(in) + " expected " + Arrays.toString(exp) + " got " + Arrays.toString(a));
    }

    public static void main(String[] args) {
        check(new int[]{2, 0, 2, 1, 1, 0}, new int[]{0, 0, 1, 1, 2, 2});
        check(new int[]{2, 0, 1}, new int[]{0, 1, 2});
        check(new int[]{1}, new int[]{1});
        check(new int[]{2, 2, 2}, new int[]{2, 2, 2});
        check(new int[]{2, 0}, new int[]{0, 2});
        check(new int[]{0, 0, 1, 1}, new int[]{0, 0, 1, 1});
        int[] big = new int[300];
        for (int i = 0; i < 300; i++) big[i] = 2 - i % 3;
        int[] bs = big.clone(); Arrays.sort(bs);
        check(big, bs);
        Random r = new Random(3);
        for (int t = 0; t < 200; t++) {
            int[] a = new int[1 + r.nextInt(12)];
            for (int i = 0; i < a.length; i++) a[i] = r.nextInt(3);
            int[] e = a.clone(); Arrays.sort(e);
            check(a, e);
        }
        System.out.println("all tests passed");
    }
}
