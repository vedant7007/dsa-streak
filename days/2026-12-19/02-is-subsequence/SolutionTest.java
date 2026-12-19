import java.util.*;

public class SolutionTest {
    static boolean brute(String s, String t) {
        int n = t.length();
        for (int mask = 0; mask < (1 << n); mask++) {
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < n; i++) if ((mask >> i & 1) == 1) sb.append(t.charAt(i));
            if (sb.toString().equals(s)) return true;
        }
        return false;
    }
    static void check(String s, String t, boolean exp) {
        boolean got = new Solution().isSubsequence(s, t);
        if (got != exp) throw new AssertionError("s=" + s + " t=" + t + " expected " + exp + " got " + got);
    }
    static String rand(Random r, int len) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < len; i++) sb.append((char) ('a' + r.nextInt(3)));
        return sb.toString();
    }
    public static void main(String[] args) {
        check("abc", "ahbgdc", true);
        check("axc", "ahbgdc", false);
        check("", "", true);
        check("", "abc", true);
        check("a", "", false);
        check("aaa", "aa", false);
        check("aa", "baba", true);
        check("ba", "ab", false);
        StringBuilder big = new StringBuilder();
        for (int i = 0; i < 10000; i++) big.append('z');
        check("zzzz", big.toString(), true);
        check("y", big.toString(), false);
        Random rnd = new Random(392);
        for (int k = 0; k < 200; k++) {
            String s = rand(rnd, rnd.nextInt(4));
            String t = rand(rnd, rnd.nextInt(9));
            check(s, t, brute(s, t));
        }
        System.out.println("all tests ok");
    }
}
