import java.util.*;

public class SolutionTest {
    static void brute(String s, int i, Set<String> dict, List<String> cur, List<String> out) {
        if (i == s.length()) {
            out.add(String.join(" ", cur));
            return;
        }
        for (int j = i + 1; j <= s.length(); j++) {
            String w = s.substring(i, j);
            if (dict.contains(w)) {
                cur.add(w);
                brute(s, j, dict, cur, out);
                cur.remove(cur.size() - 1);
            }
        }
    }
    static void check(String s, List<String> dict, List<String> exp) {
        List<String> got = new ArrayList<>(new Solution().wordBreak(s, dict));
        List<String> e = new ArrayList<>(exp);
        Collections.sort(got);
        Collections.sort(e);
        if (!got.equals(e)) throw new AssertionError("s=" + s + " dict=" + dict + " expected " + e + " got " + got);
    }
    public static void main(String[] args) {
        check("catsanddog", Arrays.asList("cat", "cats", "and", "sand", "dog"), Arrays.asList("cats and dog", "cat sand dog"));
        check("pineapplepenapple", Arrays.asList("apple", "pen", "applepen", "pine", "pineapple"),
              Arrays.asList("pine apple pen apple", "pineapple pen apple", "pine applepen apple"));
        check("catsandog", Arrays.asList("cats", "dog", "sand", "and", "cat"), new ArrayList<>());
        check("a", Arrays.asList("a"), Arrays.asList("a"));
        check("a", Arrays.asList("b"), new ArrayList<>());
        check("aaaa", Arrays.asList("a", "aa"), Arrays.asList("a a a a", "aa a a", "a aa a", "a a aa", "aa aa"));
        check("abcdefghijabcdefghij", Arrays.asList("abcdefghij"), Arrays.asList("abcdefghij abcdefghij"));
        Random rnd = new Random(140);
        for (int t = 0; t < 200; t++) {
            int n = 1 + rnd.nextInt(10);
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < n; i++) sb.append((char) ('a' + rnd.nextInt(2)));
            Set<String> d = new HashSet<>();
            int m = 1 + rnd.nextInt(5);
            while (d.size() < m) {
                int len = 1 + rnd.nextInt(3);
                StringBuilder w = new StringBuilder();
                for (int i = 0; i < len; i++) w.append((char) ('a' + rnd.nextInt(2)));
                d.add(w.toString());
            }
            List<String> exp = new ArrayList<>();
            brute(sb.toString(), 0, d, new ArrayList<>(), exp);
            check(sb.toString(), new ArrayList<>(d), exp);
        }
        System.out.println("all tests ok");
    }
}
