import java.util.*;

public class SolutionTest {
    static int bestDiff(int[] a, int t) {
        int best = Integer.MAX_VALUE;
        for (int i = 0; i < a.length; i++)
            for (int j = i + 1; j < a.length; j++)
                for (int k = j + 1; k < a.length; k++)
                    best = Math.min(best, Math.abs(a[i] + a[j] + a[k] - t));
        return best;
    }

    static void check(int[] a, int t, int exp) {
        int got = new Solution().threeSumClosest(a.clone(), t);
        if (got != exp) throw new AssertionError("nums=" + Arrays.toString(a) + " target=" + t + " expected " + exp + " got " + got);
    }

    static void checkDiff(int[] a, int t) {
        int got = new Solution().threeSumClosest(a.clone(), t);
        int d = bestDiff(a, t);
        if (Math.abs(got - t) != d) throw new AssertionError("nums=" + Arrays.toString(a) + " target=" + t + " got " + got + " but best distance is " + d);
        boolean ok = false;
        for (int i = 0; i < a.length && !ok; i++)
            for (int j = i + 1; j < a.length && !ok; j++)
                for (int k = j + 1; k < a.length && !ok; k++)
                    if (a[i] + a[j] + a[k] == got) ok = true;
        if (!ok) throw new AssertionError("sum " + got + " is not a real triple of " + Arrays.toString(a));
    }

    public static void main(String[] args) {
        check(new int[]{-1, 2, 1, -4}, 1, 2);
        check(new int[]{0, 0, 0}, 1, 0);
        check(new int[]{1, 1, 1}, -10000, 3);
        check(new int[]{-1000, -1000, -1000}, 10000, -3000);
        check(new int[]{1, 2, 3, 4}, 9, 9);
        check(new int[]{4, 0, 5, -5, 3, 3, 0, -4, -5}, -2, -2);
        int[] big = new int[500];
        Random rnd = new Random(16);
        for (int i = 0; i < 500; i++) big[i] = rnd.nextInt(2001) - 1000;
        checkDiff(big, 7777);
        for (int it = 0; it < 200; it++) {
            int[] a = new int[3 + rnd.nextInt(10)];
            for (int i = 0; i < a.length; i++) a[i] = rnd.nextInt(41) - 20;
            checkDiff(a, rnd.nextInt(121) - 60);
        }
        System.out.println("all tests ok");
    }
}
