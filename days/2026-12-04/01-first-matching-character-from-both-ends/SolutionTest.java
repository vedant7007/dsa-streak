import java.util.*;

public class SolutionTest {
    static int brute(String s) {
        int n = s.length();
        for (int i = 0; i < n; i++) if (s.charAt(i) == s.charAt(n - i - 1)) return i;
        return -1;
    }

    static void check(String s, int exp) {
        int got = new Solution().firstMatchingIndex(s);
        if (got != exp) throw new AssertionError("s=" + s + " expected " + exp + " got " + got);
    }

    public static void main(String[] args) {
        check("abcacbd", 1);
        check("abc", 1);
        check("abcdab", -1);
        check("a", 0);
        check("ab", -1);
        check("aa", 0);
        check("abba", 0);
        check("abcd", -1);
        Random rnd = new Random(1);
        for (int t = 0; t < 200; t++) {
            int n = 1 + rnd.nextInt(10);
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < n; i++) sb.append((char) ('a' + rnd.nextInt(3)));
            String s = sb.toString();
            check(s, brute(s));
        }
        System.out.println("all tests passed");
    }
}
