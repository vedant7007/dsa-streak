import java.util.*;

public class SolutionTest {
    static void check(String a, String b, boolean exp) {
        boolean got = new Solution().checkInclusion(a, b);
        if (got != exp) throw new AssertionError("s1=" + a + " s2=" + b + " expected " + exp + " got " + got);
    }

    static boolean brute(String a, String b) {
        char[] x = a.toCharArray();
        Arrays.sort(x);
        for (int i = 0; i + a.length() <= b.length(); i++) {
            char[] y = b.substring(i, i + a.length()).toCharArray();
            Arrays.sort(y);
            if (Arrays.equals(x, y)) return true;
        }
        return false;
    }

    public static void main(String[] args) {
        check("ab", "eidbaooo", true);
        check("ab", "eidboaoo", false);
        check("a", "a", true);
        check("abc", "ab", false);
        check("aab", "baa", true);
        check("aab", "abbab", false);
        check("adc", "dcda", true);
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < 10000; i++) sb.append((char) ('a' + i % 26));
        check("zyx", sb.toString(), true);
        check("aa", sb.toString(), false);
        Random r = new Random(567);
        for (int t = 0; t < 200; t++) {
            StringBuilder p = new StringBuilder(), q = new StringBuilder();
            int n = 1 + r.nextInt(4), m = 1 + r.nextInt(10);
            for (int i = 0; i < n; i++) p.append((char) ('a' + r.nextInt(3)));
            for (int i = 0; i < m; i++) q.append((char) ('a' + r.nextInt(3)));
            check(p.toString(), q.toString(), brute(p.toString(), q.toString()));
        }
        System.out.println("all tests passed");
    }
}
