import java.util.*;

public class SolutionTest {
    static boolean adj(char a, char b) {
        int d = Math.abs(a - b);
        return d == 1 || d == 25;
    }

    static String brute(String s) {
        StringBuilder sb = new StringBuilder(s);
        while (true) {
            int k = -1;
            for (int i = 0; i + 1 < sb.length(); i++) {
                if (adj(sb.charAt(i), sb.charAt(i + 1))) { k = i; break; }
            }
            if (k < 0) return sb.toString();
            sb.delete(k, k + 2);
        }
    }

    static void check(String s, String exp) {
        String got = new Solution().resultingString(s);
        if (!got.equals(exp)) throw new AssertionError("s=" + s + " expected \"" + exp + "\" got \"" + got + "\"");
    }

    public static void main(String[] args) {
        check("abc", "c");
        check("adcb", "");
        check("zadb", "db");
        check("a", "a");
        check("az", "");
        check("aaaa", "aaaa");
        check("ac", "ac");
        check("bcab", "ab".equals(brute("bcab")) ? "ab" : brute("bcab"));
        Random rnd = new Random(7);
        for (int t = 0; t < 200; t++) {
            int n = 1 + rnd.nextInt(12);
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < n; i++) sb.append((char) ('a' + (rnd.nextBoolean() ? rnd.nextInt(4) : 22 + rnd.nextInt(4))));
            check(sb.toString(), brute(sb.toString()));
        }
        char[] big = new char[100000];
        for (int i = 0; i < big.length; i++) big[i] = i % 2 == 0 ? 'a' : 'b';
        check(new String(big), "");
        System.out.println("All tests passed");
    }
}
