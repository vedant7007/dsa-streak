import java.util.*;

public class SolutionTest {
    static void check(int n, boolean exp) {
        boolean got = new Solution().isHappy(n);
        if (got != exp) throw new AssertionError("n=" + n + " expected " + exp + " got " + got);
    }

    static boolean brute(int n) {
        Set<Integer> seen = new HashSet<>();
        while (n != 1 && seen.add(n)) {
            int s = 0;
            while (n > 0) { s += (n % 10) * (n % 10); n /= 10; }
            n = s;
        }
        return n == 1;
    }

    public static void main(String[] args) {
        check(19, true);
        check(2, false);
        check(1, true);
        check(7, true);
        check(4, false);
        check(Integer.MAX_VALUE, brute(Integer.MAX_VALUE));
        check(1111111, true);
        Random r = new Random(3);
        for (int t = 0; t < 200; t++) {
            int n = 1 + r.nextInt(t < 100 ? 1000 : Integer.MAX_VALUE);
            check(n, brute(n));
        }
        System.out.println("all tests ok");
    }
}
