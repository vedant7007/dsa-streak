import java.util.*;

public class SolutionTest {
    static long brute(String s) {
        long t = 0;
        for (int i = 0; i < s.length(); i++) {
            boolean[] seen = new boolean[26];
            int d = 0;
            for (int j = i; j < s.length(); j++) {
                if (!seen[s.charAt(j) - 'a']) { seen[s.charAt(j) - 'a'] = true; d++; }
                t += d;
            }
        }
        return t;
    }
    static void check(String s, long exp) {
        long got = new Solution().appealSum(s);
        if (got != exp) throw new AssertionError("s=" + s + " expected " + exp + " got " + got);
    }
    public static void main(String[] args) {
        check("abbca", 28);
        check("code", 20);
        check("a", 1);
        check("aaaa", 10);
        check("ab", 4);
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < 100000; i++) sb.append('z');
        check(sb.toString(), 100000L * 100001 / 2);
        Random r = new Random(2262);
        for (int t = 0; t < 200; t++) {
            int n = 1 + r.nextInt(40);
            StringBuilder b = new StringBuilder();
            for (int i = 0; i < n; i++) b.append((char) ('a' + r.nextInt(1 + r.nextInt(26))));
            check(b.toString(), brute(b.toString()));
        }
        System.out.println("all tests passed");
    }
}
