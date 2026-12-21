import java.util.*;

public class SolutionTest {
    // brute: expand each encoded string into every template ('?' = unknown letter), then compare
    static void expand(String s, int i, StringBuilder cur, Set<String> out) {
        if (i == s.length()) { out.add(cur.toString()); return; }
        char c = s.charAt(i);
        if (!Character.isDigit(c)) {
            cur.append(c);
            expand(s, i + 1, cur, out);
            cur.setLength(cur.length() - 1);
            return;
        }
        int end = i;
        while (end < s.length() && Character.isDigit(s.charAt(end))) end++;
        splitRun(s, i, end, cur, out);
    }
    static void splitRun(String s, int i, int end, StringBuilder cur, Set<String> out) {
        if (i == end) { expand(s, end, cur, out); return; }
        for (int k = i + 1; k <= end; k++) {
            int v = Integer.parseInt(s.substring(i, k));
            int len = cur.length();
            for (int t = 0; t < v; t++) cur.append('?');
            splitRun(s, k, end, cur, out);
            cur.setLength(len);
        }
    }
    static boolean brute(String s1, String s2) {
        Set<String> x = new HashSet<>(), y = new HashSet<>();
        expand(s1, 0, new StringBuilder(), x);
        expand(s2, 0, new StringBuilder(), y);
        for (String p : x) for (String q : y) {
            if (p.length() != q.length()) continue;
            boolean ok = true;
            for (int i = 0; i < p.length() && ok; i++) {
                char c = p.charAt(i), d = q.charAt(i);
                if (c != '?' && d != '?' && c != d) ok = false;
            }
            if (ok) return true;
        }
        return false;
    }
    static void check(String s1, String s2, boolean exp) {
        boolean got = new Solution().possiblyEquals(s1, s2);
        if (got != exp) throw new AssertionError("s1=" + s1 + " s2=" + s2 + " expected " + exp + " got " + got);
    }
    static String rand(Random r) {
        int n = 1 + r.nextInt(6);
        StringBuilder sb = new StringBuilder();
        int run = 0;
        for (int i = 0; i < n; i++) {
            if (run < 3 && r.nextInt(2) == 0) { sb.append((char) ('1' + r.nextInt(3))); run++; }
            else { sb.append((char) ('a' + r.nextInt(2))); run = 0; }
        }
        return sb.toString();
    }
    public static void main(String[] args) {
        check("internationalization", "i18n", true);
        check("l123e", "44", true);
        check("a5b", "c5b", false);
        check("a", "a", true);
        check("a", "b", false);
        check("1", "z", true);
        check("112s", "g841", true);
        check("ab", "a", false);
        check("999", "999", true);
        check("9a", "a9", true);
        check("a999", "999a", true);
        check("98u8v8v8v89u888u998v88u98v88u9v99u989v8u", "9v898u98v888v89v998u98v9v888u9v899v998u9", false);
        Random r = new Random(21);
        for (int t = 0; t < 200; t++) {
            String s1 = rand(r), s2 = rand(r);
            check(s1, s2, brute(s1, s2));
        }
        System.out.println("all tests passed");
    }
}
