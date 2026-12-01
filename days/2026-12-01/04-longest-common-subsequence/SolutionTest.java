import java.util.*;

public class SolutionTest {
    static int brute(String a, String b) {
        int best = 0;
        for (int mask = 0; mask < (1 << a.length()); mask++) {
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < a.length(); i++) if ((mask >> i & 1) == 1) sb.append(a.charAt(i));
            String s = sb.toString();
            int j = 0;
            for (int i = 0; i < b.length() && j < s.length(); i++) if (b.charAt(i) == s.charAt(j)) j++;
            if (j == s.length()) best = Math.max(best, s.length());
        }
        return best;
    }

    static void check(String a, String b, int exp) {
        int got = new Solution().longestCommonSubsequence(a, b);
        if (got != exp) throw new AssertionError("text1=" + a + " text2=" + b + " expected " + exp + " got " + got);
    }

    public static void main(String[] args) {
        check("abcde", "ace", 3);
        check("abc", "abc", 3);
        check("abc", "def", 0);
        check("a", "a", 1);
        check("a", "b", 0);
        check("aaaa", "aa", 2);
        check("bsbininm", "jmjkbkjkv", 1);
        StringBuilder x = new StringBuilder(), y = new StringBuilder();
        for (int i = 0; i < 1000; i++) { x.append('z'); y.append(i % 2 == 0 ? 'z' : 'q'); }
        check(x.toString(), y.toString(), 500);
        Random rnd = new Random(4);
        for (int t = 0; t < 200; t++) {
            StringBuilder a = new StringBuilder(), b = new StringBuilder();
            int la = 1 + rnd.nextInt(10), lb = 1 + rnd.nextInt(10);
            for (int i = 0; i < la; i++) a.append((char) ('a' + rnd.nextInt(3)));
            for (int i = 0; i < lb; i++) b.append((char) ('a' + rnd.nextInt(3)));
            check(a.toString(), b.toString(), brute(a.toString(), b.toString()));
        }
        System.out.println("all tests passed");
    }
}
