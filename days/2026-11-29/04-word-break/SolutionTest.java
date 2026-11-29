import java.util.*;

public class SolutionTest {
    static boolean brute(String s, List<String> d) {
        if (s.isEmpty()) return true;
        for (String w : d) if (s.startsWith(w) && brute(s.substring(w.length()), d)) return true;
        return false;
    }

    static void check(String s, List<String> d, boolean exp) {
        boolean got = new Solution().wordBreak(s, d);
        if (got != exp) throw new AssertionError("s=" + s + " dict=" + d + " expected " + exp + " got " + got);
    }

    public static void main(String[] args) {
        check("leetcode", Arrays.asList("leet", "code"), true);
        check("applepenapple", Arrays.asList("apple", "pen"), true);
        check("catsandog", Arrays.asList("cats", "dog", "sand", "and", "cat"), false);
        check("a", Arrays.asList("a"), true);
        check("a", Arrays.asList("b"), false);
        check("aaaaaaa", Arrays.asList("aaaa", "aaa"), true);
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < 299; i++) sb.append('a');
        sb.append('b');
        check(sb.toString(), Arrays.asList("a", "aa", "aaa", "aaaa", "aaaaaaaaaa"), false);
        String w20 = "abcdefghijklmnopqrst";
        check(w20 + w20 + "x", Arrays.asList(w20, "x"), true);
        Random r = new Random(5);
        for (int t = 0; t < 200; t++) {
            int len = 1 + r.nextInt(10);
            StringBuilder s = new StringBuilder();
            for (int i = 0; i < len; i++) s.append((char) ('a' + r.nextInt(2)));
            Set<String> d = new LinkedHashSet<>();
            int k = 1 + r.nextInt(4);
            while (d.size() < k) {
                StringBuilder w = new StringBuilder();
                int wl = 1 + r.nextInt(3);
                for (int i = 0; i < wl; i++) w.append((char) ('a' + r.nextInt(2)));
                d.add(w.toString());
            }
            List<String> dl = new ArrayList<>(d);
            check(s.toString(), dl, brute(s.toString(), dl));
        }
        System.out.println("all tests passed");
    }
}
