import java.util.*;

public class SolutionTest {
    static void check(String s, String exp) {
        String got = new Solution().replaceDigits(s);
        if (!got.equals(exp)) throw new AssertionError("s=" + s + " expected " + exp + " got " + got);
    }

    static String brute(String s) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < s.length(); i++) {
            if (i % 2 == 0) sb.append(s.charAt(i));
            else {
                char c = s.charAt(i - 1);
                for (int k = 0; k < s.charAt(i) - '0'; k++) c++;
                sb.append(c);
            }
        }
        return sb.toString();
    }

    public static void main(String[] args) {
        check("a1c1e1", "abcdef");
        check("a1b2c3d4e", "abbdcfdhe");
        check("a", "a");
        check("z0", "zz");
        check("a9", "aj");
        check("q0q0q", "qqqqq");
        Random r = new Random(7);
        for (int t = 0; t < 200; t++) {
            int n = 1 + r.nextInt(20);
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < n; i++) {
                if (i % 2 == 0) sb.append((char) ('a' + r.nextInt(17)));
                else sb.append((char) ('0' + r.nextInt(10)));
            }
            String s = sb.toString();
            check(s, brute(s));
        }
        System.out.println("all tests ok");
    }
}
