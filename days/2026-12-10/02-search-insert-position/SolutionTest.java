import java.util.*;

public class SolutionTest {
    static int brute(int[] a, int t) {
        int i = 0;
        while (i < a.length && a[i] < t) i++;
        return i;
    }

    static void check(int[] a, int t, int exp) {
        int got = new Solution().searchInsert(a, t);
        if (got != exp) throw new AssertionError(Arrays.toString(a) + " t=" + t + " expected " + exp + " got " + got);
    }

    public static void main(String[] args) {
        check(new int[]{1, 3, 5, 6}, 5, 2);
        check(new int[]{1, 3, 5, 6}, 2, 1);
        check(new int[]{1, 3, 5, 6}, 7, 4);
        check(new int[]{1, 3, 5, 6}, 0, 0);
        check(new int[]{1}, 1, 0);
        check(new int[]{1}, 2, 1);
        check(new int[]{-10000, -5, 0, 10000}, -6, 1);
        check(new int[]{-10000, -5, 0, 10000}, 10000, 3);
        Random rnd = new Random(3);
        for (int t = 0; t < 200; t++) {
            int n = 1 + rnd.nextInt(12);
            TreeSet<Integer> s = new TreeSet<>();
            while (s.size() < n) s.add(rnd.nextInt(41) - 20);
            int[] a = new int[n];
            int k = 0;
            for (int x : s) a[k++] = x;
            int tg = rnd.nextInt(45) - 22;
            check(a, tg, brute(a, tg));
        }
        System.out.println("all tests passed");
    }
}
