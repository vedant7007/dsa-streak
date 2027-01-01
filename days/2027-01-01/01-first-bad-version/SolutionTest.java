import java.util.*;

public class SolutionTest {
    static void check(int n, int bad) {
        VersionControl.bad = bad;
        VersionControl.calls = 0;
        int got = new Solution().firstBadVersion(n);
        if (got != bad) throw new AssertionError("n=" + n + " bad=" + bad + " expected " + bad + " got " + got);
        if (VersionControl.calls > 32) throw new AssertionError("too many API calls: " + VersionControl.calls + " for n=" + n);
    }

    public static void main(String[] args) {
        check(5, 4);
        check(1, 1);
        check(2, 1);
        check(2, 2);
        check(Integer.MAX_VALUE, Integer.MAX_VALUE);
        check(Integer.MAX_VALUE, 1);
        check(Integer.MAX_VALUE, Integer.MAX_VALUE - 1);
        check(Integer.MAX_VALUE, 1 << 30);
        Random rnd = new Random(278);
        for (int it = 0; it < 200; it++) {
            int n = 1 + rnd.nextInt(it < 100 ? 50 : Integer.MAX_VALUE);
            int bad = 1 + rnd.nextInt(n);
            check(n, bad);
        }
        System.out.println("all tests ok");
    }
}
