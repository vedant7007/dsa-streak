import java.util.*;

public class SolutionTest {
    static void check(String s, String exp) {
        String got = new Solution().shortestPalindrome(s);
        if (!got.equals(exp)) throw new AssertionError("s=" + s + " expected " + exp + " got " + got);
    }

    static boolean pal(String s, int r) {
        for (int i = 0, j = r - 1; i < j; i++, j--) if (s.charAt(i) != s.charAt(j)) return false;
        return true;
    }

    static String brute(String s) {
        int k = s.length();
        while (k > 0 && !pal(s, k)) k--;
        return new StringBuilder(s.substring(k)).reverse() + s;
    }

    public static void main(String[] args) {
        check("aacecaaa", "aaacecaaa");
        check("abcd", "dcbabcd");
        check("", "");
        check("a", "a");
        check("aba", "aba");
        check("aaaa", "aaaa");
        check("abb", "bbabb");
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < 50000; i++) sb.append('a');
        sb.setCharAt(25000, 'b');
        String big = sb.toString();
        check(big, brute(big));
        Random r = new Random(214);
        for (int t = 0; t < 200; t++) {
            StringBuilder q = new StringBuilder();
            int m = r.nextInt(10);
            for (int i = 0; i < m; i++) q.append((char) ('a' + r.nextInt(2)));
            check(q.toString(), brute(q.toString()));
        }
        System.out.println("all tests passed");
    }
}
