import java.util.*;

public class SolutionTest {
    static void check(String s, String p, boolean exp) {
        boolean got = new Solution().isMatch(s, p);
        if (got != exp) throw new AssertionError("s=\"" + s + "\" p=\"" + p + "\" expected " + exp + " got " + got);
    }
    static boolean brute(String s, String p) {
        if (p.isEmpty()) return s.isEmpty();
        char c = p.charAt(0);
        if (c == '*') {
            for (int k = 0; k <= s.length(); k++) if (brute(s.substring(k), p.substring(1))) return true;
            return false;
        }
        if (s.isEmpty()) return false;
        return (c == '?' || c == s.charAt(0)) && brute(s.substring(1), p.substring(1));
    }
    public static void main(String[] args) {
        check("aa", "a", false);
        check("aa", "*", true);
        check("cb", "?a", false);
        check("", "", true);
        check("", "***", true);
        check("", "?", false);
        check("a", "", false);
        check("adceb", "*a*b", true);
        check("acdcb", "a*c?b", false);
        check("abc", "a**c", true);
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < 2000; i++) sb.append('a');
        String big = sb.toString();
        check(big, "*a*a*a*a*b", false);
        check(big, "a*" + "?".repeat(1998) + "*", true);
        Random r = new Random(44);
        String pc = "ab?*";
        for (int t = 0; t < 200; t++) {
            StringBuilder a = new StringBuilder(), b = new StringBuilder();
            int n = r.nextInt(7), m = r.nextInt(7);
            for (int i = 0; i < n; i++) a.append((char) ('a' + r.nextInt(2)));
            for (int i = 0; i < m; i++) b.append(pc.charAt(r.nextInt(4)));
            check(a.toString(), b.toString(), brute(a.toString(), b.toString()));
        }
        System.out.println("all tests passed");
    }
}
