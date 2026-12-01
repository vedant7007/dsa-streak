import java.util.*;

public class SolutionTest {
    static int brute(int n, int a, int b, int c) {
        int k = 0;
        for (int x = 1; ; x++) {
            if (x % a == 0 || x % b == 0 || x % c == 0) k++;
            if (k == n) return x;
        }
    }

    static void check(int n, int a, int b, int c, int exp) {
        int got = new Solution().nthUglyNumber(n, a, b, c);
        if (got != exp) throw new AssertionError("n=" + n + " a=" + a + " b=" + b + " c=" + c + " expected " + exp + " got " + got);
    }

    public static void main(String[] args) {
        check(3, 2, 3, 5, 4);
        check(4, 2, 3, 4, 6);
        check(5, 2, 11, 13, 10);
        check(1, 1, 1, 1, 1);
        check(1000000000, 2, 217983653, 336916467, 1999999984);
        check(5, 2, 2, 2, 10);
        check(1000000000, 1, 1, 1, 1000000000);
        check(1, 1000000000, 1000000000, 1000000000, 1000000000);
        Random rnd = new Random(1);
        for (int t = 0; t < 200; t++) {
            int n = 1 + rnd.nextInt(60), a = 1 + rnd.nextInt(20), b = 1 + rnd.nextInt(20), c = 1 + rnd.nextInt(20);
            check(n, a, b, c, brute(n, a, b, c));
        }
        System.out.println("all tests passed");
    }
}
