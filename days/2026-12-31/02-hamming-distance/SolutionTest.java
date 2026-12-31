import java.util.*;

public class SolutionTest {
    static int brute(int x, int y) {
        int c = 0;
        for (int b = 0; b < 31; b++) if (((x >> b) & 1) != ((y >> b) & 1)) c++;
        return c;
    }

    static void check(int x, int y, int exp) {
        int got = new Solution().hammingDistance(x, y);
        if (got != exp) throw new AssertionError("x=" + x + " y=" + y + " expected " + exp + " got " + got);
    }

    public static void main(String[] args) {
        check(1, 4, 2);
        check(3, 1, 1);
        check(0, 0, 0);
        check(7, 7, 0);
        check(0, Integer.MAX_VALUE, 31);
        check(Integer.MAX_VALUE, 1, 30);
        Random rnd = new Random(461);
        for (int it = 0; it < 200; it++) {
            int x = rnd.nextInt(Integer.MAX_VALUE), y = rnd.nextInt(Integer.MAX_VALUE);
            check(x, y, brute(x, y));
        }
        System.out.println("all tests ok");
    }
}
