import java.util.*;

public class SolutionTest {
    static void check(int n, int exp) {
        int got = new Solution().reverseBits(n);
        if (got != exp) throw new AssertionError("n=" + n + " expected " + exp + " got " + got);
    }

    static int brute(int n) {
        String s = String.format("%32s", Integer.toBinaryString(n)).replace(' ', '0');
        return (int) Long.parseLong(new StringBuilder(s).reverse().toString(), 2);
    }

    public static void main(String[] args) {
        check(43261596, 964176192);
        check(2147483644, 1073741822);
        check(0, 0);
        check(2, 1073741824);
        check(Integer.MAX_VALUE - 1, 0x7FFFFFFE);
        check(1 << 30, 2);
        Random r = new Random(190);
        for (int t = 0; t < 200; t++) {
            int n = r.nextInt(Integer.MAX_VALUE) & ~1;
            check(n, brute(n));
        }
        System.out.println("all tests passed");
    }
}
