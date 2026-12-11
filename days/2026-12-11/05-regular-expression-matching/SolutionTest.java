import java.util.*;

public class SolutionTest {
    static boolean brute(String s, String p) {
        if (p.isEmpty()) return s.isEmpty();
        boolean first = !s.isEmpty() && (p.charAt(0) == '.' || p.charAt(0) == s.charAt(0));
        if (p.length() >= 2 && p.charAt(1) == '*')
            return brute(s, p.substring(2)) || (first && brute(s.substring(1), p));
        return first && brute(s.substring(1), p.substring(1));
    }
    static void check(String s, String p, boolean exp) {
        boolean got = new Solution().isMatch(s, p);
        if (got != exp) throw new AssertionError("s=" + s + " p=" + p + " expected " + exp + " got " + got);
    }
    public static void main(String[] args) {
        check("aa", "a", false);
        check("aa", "a*", true);
        check("ab", ".*", true);
        check("a", "a", true);
        check("aab", "c*a*b", true);
        check("mississippi", "mis*is*p*.", false);
        check("ab", ".*c", false);
        check("aaa", "a*a", true);
        check("a", "ab*", true);
        check("aaaaaaaaaaaaaaaaaaab", "a*a*a*a*a*a*a*a*a*c", false);
        Random r = new Random(9);
        String sa = "ab", pa = "ab.*";
        for (int k = 0; k < 3000; k++) {
            StringBuilder s = new StringBuilder(), p = new StringBuilder();
            int ls = 1 + r.nextInt(6), lp = 1 + r.nextInt(6);
            for (int i = 0; i < ls; i++) s.append(sa.charAt(r.nextInt(2)));
            for (int i = 0; i < lp; i++) {
                char c = pa.charAt(r.nextInt(3));
                p.append(c);
                if (r.nextInt(3) == 0) p.append('*');
            }
            check(s.toString(), p.toString(), brute(s.toString(), p.toString()));
        }
        System.out.println("all tests passed");
    }
}
