import java.util.*;

public class SolutionTest {
    static int brute(int[] c, int idx, int amt) {
        if (amt == 0) return 1;
        if (idx == c.length) return 0;
        int ways = 0;
        for (int k = 0; k * c[idx] <= amt; k++) ways += brute(c, idx + 1, amt - k * c[idx]);
        return ways;
    }

    static void check(int amt, int[] c, int exp) {
        int got = new Solution().change(amt, c.clone());
        if (got != exp) throw new AssertionError("amount=" + amt + " coins=" + Arrays.toString(c) + " expected " + exp + " got " + got);
    }

    public static void main(String[] args) {
        check(5, new int[]{1, 2, 5}, 4);
        check(3, new int[]{2}, 0);
        check(10, new int[]{10}, 1);
        check(0, new int[]{7}, 1);
        check(0, new int[]{1, 2}, 1);
        check(1, new int[]{5000}, 0);
        check(4, new int[]{1}, 1);
        check(4, new int[]{2, 1}, 3);
        check(100, new int[]{1, 5, 10, 25, 50}, 292);
        Random rnd = new Random(518);
        for (int t = 0; t < 200; t++) {
            int n = 1 + rnd.nextInt(4);
            Set<Integer> s = new LinkedHashSet<>();
            while (s.size() < n) s.add(1 + rnd.nextInt(10));
            int[] c = new int[n];
            int i = 0;
            for (int x : s) c[i++] = x;
            int amt = rnd.nextInt(30);
            check(amt, c, brute(c, 0, amt));
        }
        System.out.println("All tests passed");
    }
}
