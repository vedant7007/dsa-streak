import java.util.*;

public class SolutionTest {
    static int brute(int[] a) {
        int cnt = 0;
        for (int i = 0; i < a.length; i++)
            for (int j = i + 1; j < a.length; j++)
                if ((long) a[i] > 2L * a[j]) cnt++;
        return cnt;
    }
    static void check(int[] a, int exp) {
        int got = new Solution().reversePairs(a.clone());
        if (got != exp) throw new AssertionError("nums=" + Arrays.toString(a) + " expected " + exp + " got " + got);
    }
    public static void main(String[] args) {
        check(new int[]{1, 3, 2, 3, 1}, 2);
        check(new int[]{2, 4, 3, 5, 1}, 3);
        check(new int[]{5}, 0);
        check(new int[]{2, 1}, 0);
        check(new int[]{3, 1}, 1);
        check(new int[]{-5, -5}, 1);
        check(new int[]{Integer.MAX_VALUE, Integer.MAX_VALUE, Integer.MAX_VALUE}, 0);
        check(new int[]{Integer.MAX_VALUE, Integer.MIN_VALUE}, 1);
        check(new int[]{Integer.MIN_VALUE, Integer.MIN_VALUE}, 1);
        int[] big = new int[50000];
        for (int i = 0; i < big.length; i++) big[i] = big.length - i;
        check(big, brute(big));
        Random rnd = new Random(13);
        for (int t = 0; t < 200; t++) {
            int n = 1 + rnd.nextInt(12);
            int[] a = new int[n];
            for (int i = 0; i < n; i++) a[i] = rnd.nextInt(3) == 0 ? rnd.nextInt() : rnd.nextInt(21) - 10;
            check(a, brute(a));
        }
        System.out.println("all tests ok");
    }
}
