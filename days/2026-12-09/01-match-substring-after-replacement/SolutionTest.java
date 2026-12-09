import java.util.*;

public class SolutionTest {
    static boolean brute(String s, String sub, char[][] mp) {
        Set<String> set = new HashSet<>();
        for (char[] x : mp) set.add(x[0] + "," + x[1]);
        for (int i = 0; i + sub.length() <= s.length(); i++) {
            boolean good = true;
            for (int j = 0; j < sub.length(); j++) {
                char a = sub.charAt(j), b = s.charAt(i + j);
                if (a != b && !set.contains(a + "," + b)) { good = false; break; }
            }
            if (good) return true;
        }
        return false;
    }

    static void check(String s, String sub, char[][] mp, boolean exp, String name) {
        boolean got = new Solution().matchReplacement(s, sub, mp);
        if (got != exp) throw new AssertionError(name + ": expected " + exp + " got " + got);
    }

    public static void main(String[] args) {
        check("fool3e7bar", "leet", new char[][]{{'e','3'},{'t','7'},{'t','8'}}, true, "ex1");
        check("fooleetbar", "f00l", new char[][]{{'o','0'}}, false, "ex2");
        check("Fool33tbaR", "leetd", new char[][]{{'e','3'},{'t','7'},{'t','8'},{'d','b'},{'p','b'}}, true, "ex3");
        check("a", "a", new char[][]{}, true, "single same");
        check("a", "b", new char[][]{}, false, "single diff no map");
        check("a", "b", new char[][]{{'b','a'}}, true, "single mapped");
        check("ab", "ab", new char[][]{{'a','b'}}, true, "exact whole");
        check("Ab", "ab", new char[][]{}, false, "case sensitive");
        check("abc", "abcd", new char[][]{}, false, "sub longer");
        Random r = new Random(7);
        String al = "abc01";
        for (int t = 0; t < 200; t++) {
            int n = 1 + r.nextInt(8), m = 1 + r.nextInt(n);
            StringBuilder a = new StringBuilder(), b = new StringBuilder();
            for (int i = 0; i < n; i++) a.append(al.charAt(r.nextInt(5)));
            for (int i = 0; i < m; i++) b.append(al.charAt(r.nextInt(5)));
            int k = r.nextInt(6);
            char[][] mp = new char[k][];
            for (int i = 0; i < k; i++) {
                char x = al.charAt(r.nextInt(5)), y;
                do { y = al.charAt(r.nextInt(5)); } while (y == x);
                mp[i] = new char[]{x, y};
            }
            boolean exp = brute(a.toString(), b.toString(), mp);
            check(a.toString(), b.toString(), mp, exp, "random " + t);
        }
        System.out.println("All tests passed");
    }
}
