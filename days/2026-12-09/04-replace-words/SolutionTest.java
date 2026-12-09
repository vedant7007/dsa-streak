import java.util.*;

public class SolutionTest {
    static String brute(List<String> dict, String s) {
        String[] ws = s.split(" ");
        for (int k = 0; k < ws.length; k++) {
            String best = null;
            for (String d : dict) if (ws[k].startsWith(d) && (best == null || d.length() < best.length())) best = d;
            if (best != null) ws[k] = best;
        }
        return String.join(" ", ws);
    }

    static void check(List<String> d, String s, String exp, String name) {
        String got = new Solution().replaceWords(d, s);
        if (!got.equals(exp)) throw new AssertionError(name + ": expected \"" + exp + "\" got \"" + got + "\"");
    }

    public static void main(String[] args) {
        check(Arrays.asList("cat","bat","rat"), "the cattle was rattled by the battery", "the cat was rat by the bat", "ex1");
        check(Arrays.asList("a","b","c"), "aadsfasf absbs bbab cadsfafs", "a a b c", "ex2");
        check(Arrays.asList("abc"), "ab", "ab", "word shorter than root");
        check(Arrays.asList("a","aa","aaa"), "aaaa", "a", "shortest root wins");
        check(Arrays.asList("cat"), "cat", "cat", "word equals root");
        check(Arrays.asList("xyz"), "hello world", "hello world", "no match");
        check(Arrays.asList("ab","ab"), "abab", "ab", "duplicate roots");
        Random r = new Random(5);
        for (int t = 0; t < 200; t++) {
            List<String> d = new ArrayList<>();
            int k = 1 + r.nextInt(4);
            for (int i = 0; i < k; i++) d.add(rnd(r, 1 + r.nextInt(3)));
            StringBuilder sb = new StringBuilder();
            int w = 1 + r.nextInt(5);
            for (int i = 0; i < w; i++) { if (i > 0) sb.append(' '); sb.append(rnd(r, 1 + r.nextInt(5))); }
            check(d, sb.toString(), brute(d, sb.toString()), "random " + t);
        }
        System.out.println("All tests passed");
    }

    static String rnd(Random r, int len) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < len; i++) sb.append((char) ('a' + r.nextInt(3)));
        return sb.toString();
    }
}
