import java.util.*;

public class SolutionTest {
    static void check(String s, String p, List<Integer> exp) {
        List<Integer> got = new ArrayList<>(new Solution().findAnagrams(s, p));
        List<Integer> e = new ArrayList<>(exp);
        Collections.sort(got);
        Collections.sort(e);
        if (!got.equals(e)) throw new AssertionError("s=" + s + " p=" + p + " expected " + e + " got " + got);
    }

    static List<Integer> brute(String s, String p) {
        List<Integer> res = new ArrayList<>();
        char[] pc = p.toCharArray();
        Arrays.sort(pc);
        for (int i = 0; i + p.length() <= s.length(); i++) {
            char[] w = s.substring(i, i + p.length()).toCharArray();
            Arrays.sort(w);
            if (Arrays.equals(w, pc)) res.add(i);
        }
        return res;
    }

    public static void main(String[] args) {
        check("cbaebabacd", "abc", List.of(0, 6));
        check("abab", "ab", List.of(0, 1, 2));
        check("a", "a", List.of(0));
        check("a", "ab", List.of());
        check("aaaaa", "aa", List.of(0, 1, 2, 3));
        check("abc", "d", List.of());
        StringBuilder big = new StringBuilder();
        for (int i = 0; i < 30000; i++) big.append('a');
        List<Integer> all = new ArrayList<>();
        for (int i = 0; i <= 30000 - 1000; i++) all.add(i);
        check(big.toString(), big.substring(0, 1000), all);
        Random r = new Random(11);
        for (int t = 0; t < 200; t++) {
            StringBuilder s = new StringBuilder(), p = new StringBuilder();
            int n = 1 + r.nextInt(15), m = 1 + r.nextInt(4);
            for (int i = 0; i < n; i++) s.append((char) ('a' + r.nextInt(3)));
            for (int i = 0; i < m; i++) p.append((char) ('a' + r.nextInt(3)));
            check(s.toString(), p.toString(), brute(s.toString(), p.toString()));
        }
        System.out.println("all tests ok");
    }
}
