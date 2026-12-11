import java.util.*;

public class SolutionTest {
    static boolean isSub(String a, String b) {
        int i = 0;
        for (int j = 0; j < b.length() && i < a.length(); j++) if (a.charAt(i) == b.charAt(j)) i++;
        return i == a.length();
    }
    static boolean brute(String s, String t) {
        if (isSub(s, t)) return true;
        char[] c = s.toCharArray();
        for (int i = 0; i < c.length; i++) {
            char o = c[i];
            for (char x = 'a'; x <= 'z'; x++) {
                c[i] = x;
                if (isSub(new String(c), t)) return true;
            }
            c[i] = o;
        }
        return false;
    }
    static void check(String s, String t, boolean exp) {
        boolean got = new Solution().canMakeSubsequence(s, t);
        if (got != exp) throw new AssertionError("s=" + s + " t=" + t + " expected " + exp + " got " + got);
    }
    public static void main(String[] args) {
        check("cat", "chat", true);
        check("plane", "apple", false);
        check("a", "b", true);
        check("ab", "a", false);
        check("abc", "abc", true);
        check("zzz", "abc", false);
        check("xbc", "abc", true);
        check("aaaa", "aaab", true);
        Random r = new Random(7);
        for (int k = 0; k < 2000; k++) {
            String s = rnd(r, 1 + r.nextInt(5)), t = rnd(r, 1 + r.nextInt(7));
            check(s, t, brute(s, t));
        }
        StringBuilder a = new StringBuilder(), b = new StringBuilder();
        for (int i = 0; i < 100000; i++) { a.append('a'); b.append('a'); }
        a.setCharAt(50000, 'z');
        check(a.toString(), b.toString(), true);
        System.out.println("all tests passed");
    }
    static String rnd(Random r, int len) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < len; i++) sb.append((char) ('a' + r.nextInt(3)));
        return sb.toString();
    }
}
