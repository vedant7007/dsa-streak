import java.util.*;

public class SolutionTest {
    static long ref(long x) {
        long r = (long) Math.sqrt((double) x);
        while (r * r > x) r--;
        while ((r + 1) * (r + 1) <= x) r++;
        return r;
    }

    static void check(int x, int exp) {
        int got = new Solution().mySqrt(x);
        if (got != exp) throw new AssertionError("x=" + x + " expected " + exp + " got " + got);
    }

    public static void main(String[] args) {
        check(4, 2);
        check(8, 2);
        check(0, 0);
        check(1, 1);
        check(2, 1);
        check(3, 1);
        check(Integer.MAX_VALUE, 46340);
        check(2147395600, 46340);
        check(2147395599, 46339);
        for (int x = 0; x <= 200; x++) check(x, (int) ref(x));
        Random rnd = new Random(11);
        for (int it = 0; it < 200; it++) {
            int x = rnd.nextInt(Integer.MAX_VALUE);
            check(x, (int) ref(x));
        }
        System.out.println("all tests ok");
    }
}
