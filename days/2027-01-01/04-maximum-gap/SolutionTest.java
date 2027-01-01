import java.util.*;

public class SolutionTest {
    static int brute(int[] a) {
        int[] s = a.clone();
        Arrays.sort(s);
        int r = 0;
        for (int i = 1; i < s.length; i++) r = Math.max(r, s[i] - s[i - 1]);
        return r;
    }

    static void check(int[] a, int exp) {
        int got = new Solution().maximumGap(a.clone());
        if (got != exp) throw new AssertionError("nums=" + (a.length <= 30 ? Arrays.toString(a) : "len " + a.length) + " expected " + exp + " got " + got);
    }

    public static void main(String[] args) {
        check(new int[]{3, 6, 9, 1}, 3);
        check(new int[]{10}, 0);
        check(new int[]{5, 5, 5, 5}, 0);
        check(new int[]{0, 1000000000}, 1000000000);
        check(new int[]{1, 1, 1, 1000000000, 0}, 999999999);
        check(new int[]{1, 2, 3, 4, 5}, 1);
        check(new int[]{100, 3, 2, 1}, 97);
        Random rnd = new Random(164);
        int[] big = new int[100000];
        for (int i = 0; i < big.length; i++) big[i] = rnd.nextInt(1000000001);
        check(big, brute(big));
        for (int it = 0; it < 200; it++) {
            int[] a = new int[1 + rnd.nextInt(15)];
            int hi = (it % 2 == 0) ? 30 : 1000000001;
            for (int i = 0; i < a.length; i++) a[i] = rnd.nextInt(hi);
            check(a, brute(a));
        }
        System.out.println("all tests ok");
    }
}
