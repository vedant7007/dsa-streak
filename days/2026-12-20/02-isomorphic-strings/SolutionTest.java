import java.util.*;

public class SolutionTest {
    static boolean brute(String s, String t) {
        Map<Character, Character> f = new HashMap<>(), g = new HashMap<>();
        for (int i = 0; i < s.length(); i++) {
            char x = s.charAt(i), y = t.charAt(i);
            if (f.containsKey(x) && f.get(x) != y) return false;
            if (g.containsKey(y) && g.get(y) != x) return false;
            f.put(x, y); g.put(y, x);
        }
        return true;
    }
    static void check(String s, String t, boolean exp) {
        boolean got = new Solution().isIsomorphic(s, t);
        if (got != exp) throw new AssertionError(s + "," + t + " expected " + exp + " got " + got);
    }
    public static void main(String[] args) {
        check("egg", "add", true);
        check("f11", "b23", false);
        check("paper", "title", true);
        check("foo", "bar", false);
        check("a", "a", true);
        check("ab", "aa", false);
        check("badc", "baba", false);
        check("13", "42", true);
        check("~ !", "!~ ", true);
        Random r = new Random(3);
        for (int k = 0; k < 200; k++) {
            int n = 1 + r.nextInt(8);
            StringBuilder a = new StringBuilder(), b = new StringBuilder();
            for (int i = 0; i < n; i++) { a.append((char) ('a' + r.nextInt(3))); b.append((char) ('x' + r.nextInt(3))); }
            check(a.toString(), b.toString(), brute(a.toString(), b.toString()));
        }
        System.out.println("all tests passed");
    }
}
