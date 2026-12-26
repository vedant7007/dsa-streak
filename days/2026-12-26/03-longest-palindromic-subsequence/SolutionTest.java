import java.util.*;

public class SolutionTest {
    static int brute(String s) {
        int n = s.length(), best = 0;
        for (int mask = 1; mask < (1 << n); mask++) {
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < n; i++) if ((mask >> i & 1) == 1) sb.append(s.charAt(i));
            String t = sb.toString();
            if (t.equals(sb.reverse().toString())) best = Math.max(best, t.length());
        }
        return best;
    }
    static void check(String s, int exp) {
        int got = new Solution().longestPalindromeSubseq(s);
        if (got != exp) throw new AssertionError("\"" + s + "\" expected " + exp + " got " + got);
    }
    public static void main(String[] args) {
        check("bbbab", 4);
        check("cbbd", 2);
        check("a", 1);
        check("ab", 1);
        check("aaaa", 4);
        check("abcba", 5);
        check("character", 5);
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < 1000; i++) sb.append('z');
        check(sb.toString(), 1000);
        Random r = new Random(516);
        for (int t = 0; t < 200; t++) {
            int n = 1 + r.nextInt(12);
            StringBuilder x = new StringBuilder();
            for (int i = 0; i < n; i++) x.append((char) ('a' + r.nextInt(3)));
            check(x.toString(), brute(x.toString()));
        }
        System.out.println("all tests passed");
    }
}
