import java.util.*;

public class SolutionTest {
    static long brute(String s, String t, int i, int j) {
        if (j == t.length()) return 1;
        if (i == s.length()) return 0;
        long r = brute(s, t, i + 1, j);
        if (s.charAt(i) == t.charAt(j)) r += brute(s, t, i + 1, j + 1);
        return r;
    }
    static void check(String s, String t, long exp) {
        int got = new Solution().numDistinct(s, t);
        if (got != exp) throw new AssertionError("s=" + s + " t=" + t + " expected " + exp + " got " + got);
    }
    public static void main(String[] args) {
        check("rabbbit", "rabbit", 3);
        check("babgbag", "bag", 5);
        check("a", "a", 1);
        check("a", "b", 0);
        check("abc", "abcd", 0);
        check("aaaa", "aa", 6);
        check("Aa", "a", 1);
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < 1000; i++) sb.append('a');
        check(sb.toString(), "a", 1000);
        check(sb.toString(), "aaa", 1000L * 999 * 998 / 6);
        check(sb.toString(), sb.toString(), 1);
        Random rnd = new Random(5);
        for (int k = 0; k < 200; k++) {
            int n = 1 + rnd.nextInt(12), m = 1 + rnd.nextInt(4);
            StringBuilder a = new StringBuilder(), b = new StringBuilder();
            for (int i = 0; i < n; i++) a.append((char) ('a' + rnd.nextInt(3)));
            for (int i = 0; i < m; i++) b.append((char) ('a' + rnd.nextInt(3)));
            check(a.toString(), b.toString(), brute(a.toString(), b.toString(), 0, 0));
        }
        System.out.println("all tests ok");
    }
}
