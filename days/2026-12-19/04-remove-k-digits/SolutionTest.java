import java.math.BigInteger;
import java.util.*;

public class SolutionTest {
    static String best;
    static void go(String num, int i, int k, StringBuilder cur) {
        if (i == num.length()) {
            if (k != 0) return;
            String v = cur.length() == 0 ? "0" : new BigInteger(cur.toString()).toString();
            if (best == null || new BigInteger(v).compareTo(new BigInteger(best)) < 0) best = v;
            return;
        }
        if (k > 0) go(num, i + 1, k - 1, cur);
        cur.append(num.charAt(i));
        go(num, i + 1, k, cur);
        cur.deleteCharAt(cur.length() - 1);
    }
    static String brute(String num, int k) {
        best = null;
        go(num, 0, k, new StringBuilder());
        return best;
    }
    static void check(String num, int k, String exp) {
        String got = new Solution().removeKdigits(num, k);
        if (!got.equals(exp)) throw new AssertionError("num=" + num + " k=" + k + " expected " + exp + " got " + got);
    }
    public static void main(String[] args) {
        check("1432219", 3, "1219");
        check("10200", 1, "200");
        check("10", 2, "0");
        check("9", 1, "0");
        check("112", 1, "11");
        check("12345", 2, "123");
        check("54321", 2, "321");
        check("100200", 1, "200");
        check("1111", 2, "11");
        StringBuilder big = new StringBuilder();
        for (int i = 0; i < 100000; i++) big.append((char) ('0' + (9 - i % 10)));
        String r = new Solution().removeKdigits(big.toString(), 50000);
        if (r.length() > 50000) throw new AssertionError("big length wrong " + r.length());
        Random rnd = new Random(402);
        for (int t = 0; t < 200; t++) {
            int n = 1 + rnd.nextInt(9);
            StringBuilder sb = new StringBuilder();
            sb.append((char) ('1' + rnd.nextInt(9)));
            for (int i = 1; i < n; i++) sb.append((char) ('0' + rnd.nextInt(10)));
            String num = n == 1 && rnd.nextBoolean() ? "0" : sb.toString();
            int k = 1 + rnd.nextInt(num.length());
            check(num, k, brute(num, k));
        }
        System.out.println("all tests ok");
    }
}
