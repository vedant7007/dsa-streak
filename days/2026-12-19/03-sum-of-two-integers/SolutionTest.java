import java.util.*;

public class SolutionTest {
    static void check(int a, int b) {
        int got = new Solution().getSum(a, b);
        if (got != a + b) throw new AssertionError("a=" + a + " b=" + b + " expected " + (a + b) + " got " + got);
    }
    public static void main(String[] args) {
        check(1, 2);
        check(-2, 3);
        check(0, 0);
        check(-1, 1);
        check(-1000, -1000);
        check(1000, 1000);
        check(-1000, 1000);
        check(7, -9);
        for (int a = -1000; a <= 1000; a += 7)
            for (int b = -1000; b <= 1000; b += 13) check(a, b);
        Random rnd = new Random(371);
        for (int t = 0; t < 200; t++) check(rnd.nextInt(2001) - 1000, rnd.nextInt(2001) - 1000);
        System.out.println("all tests ok");
    }
}
