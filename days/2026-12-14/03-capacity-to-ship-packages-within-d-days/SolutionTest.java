import java.util.*;

public class SolutionTest {
    static int brute(int[] w, int days) {
        for (int cap = 1; ; cap++) {
            int need = 1, cur = 0;
            boolean ok = true;
            for (int x : w) {
                if (x > cap) { ok = false; break; }
                if (cur + x > cap) { need++; cur = 0; }
                cur += x;
            }
            if (ok && need <= days) return cap;
        }
    }
    static void check(int[] w, int days, int exp) {
        int got = new Solution().shipWithinDays(w.clone(), days);
        if (got != exp) throw new AssertionError("w=" + Arrays.toString(w) + " days=" + days + " expected " + exp + " got " + got);
    }
    public static void main(String[] args) {
        check(new int[]{1, 2, 3, 4, 5, 6, 7, 8, 9, 10}, 5, 15);
        check(new int[]{3, 2, 2, 4, 1, 4}, 3, 6);
        check(new int[]{1, 2, 3, 1, 1}, 4, 3);
        check(new int[]{7}, 1, 7);
        check(new int[]{5, 5, 5, 5}, 4, 5);
        check(new int[]{5, 5, 5, 5}, 1, 20);
        int[] big = new int[50000];
        Arrays.fill(big, 500);
        check(big, 1, 25000000);
        check(big, 50000, 500);
        Random rnd = new Random(5);
        for (int t = 0; t < 200; t++) {
            int n = 1 + rnd.nextInt(10);
            int[] w = new int[n];
            for (int i = 0; i < n; i++) w[i] = 1 + rnd.nextInt(20);
            int days = 1 + rnd.nextInt(n);
            check(w, days, brute(w, days));
        }
        System.out.println("all tests ok");
    }
}
