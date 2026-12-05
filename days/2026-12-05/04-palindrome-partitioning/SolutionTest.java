import java.util.*;

public class SolutionTest {
    static boolean pal(String s) {
        return new StringBuilder(s).reverse().toString().equals(s);
    }

    static List<String> brute(String s) {
        int n = s.length();
        List<String> out = new ArrayList<>();
        for (int mask = 0; mask < (1 << (n - 1)); mask++) {
            List<String> parts = new ArrayList<>();
            int st = 0;
            boolean ok = true;
            for (int i = 0; i < n; i++) {
                if (i == n - 1 || (mask >> i & 1) == 1) {
                    String p = s.substring(st, i + 1);
                    if (!pal(p)) { ok = false; break; }
                    parts.add(p);
                    st = i + 1;
                }
            }
            if (ok) out.add(parts.toString());
        }
        Collections.sort(out);
        return out;
    }

    static List<String> norm(List<List<String>> r) {
        List<String> out = new ArrayList<>();
        for (List<String> l : r) out.add(l.toString());
        Collections.sort(out);
        return out;
    }

    static void check(String s, List<String> exp) {
        List<String> got = norm(new Solution().partition(s));
        if (!got.equals(exp)) throw new AssertionError("s=" + s + " expected " + exp + " got " + got);
    }

    public static void main(String[] args) {
        check("aab", norm(List.of(List.of("a", "a", "b"), List.of("aa", "b"))));
        check("a", norm(List.of(List.of("a"))));
        check("ab", norm(List.of(List.of("a", "b"))));
        check("aba", norm(List.of(List.of("a", "b", "a"), List.of("aba"))));
        check("aaa", norm(List.of(List.of("a", "a", "a"), List.of("aa", "a"), List.of("a", "aa"), List.of("aaa"))));
        int cnt = new Solution().partition("aaaaaaaaaaaaaaaa").size();
        if (cnt != 1 << 15) throw new AssertionError("16 a's expected 32768 got " + cnt);
        Random rnd = new Random(3);
        for (int t = 0; t < 200; t++) {
            int n = 1 + rnd.nextInt(10);
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < n; i++) sb.append((char) ('a' + rnd.nextInt(2)));
            check(sb.toString(), brute(sb.toString()));
        }
        System.out.println("All tests passed");
    }
}
