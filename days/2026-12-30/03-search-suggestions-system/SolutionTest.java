import java.util.*;

public class SolutionTest {
    static List<List<String>> brute(String[] products, String w) {
        String[] p = products.clone();
        Arrays.sort(p);
        List<List<String>> res = new ArrayList<>();
        for (int i = 1; i <= w.length(); i++) {
            String pre = w.substring(0, i);
            List<String> cur = new ArrayList<>();
            for (String s : p) if (s.startsWith(pre) && cur.size() < 3) cur.add(s);
            res.add(cur);
        }
        return res;
    }

    static void check(String[] products, String w, List<List<String>> exp) {
        List<List<String>> got = new Solution().suggestedProducts(products.clone(), w);
        if (!got.equals(exp)) throw new AssertionError("products=" + Arrays.toString(products) + " word=" + w + " expected " + exp + " got " + got);
    }

    public static void main(String[] args) {
        check(new String[]{"mobile", "mouse", "moneypot", "monitor", "mousepad"}, "mouse",
                List.of(List.of("mobile", "moneypot", "monitor"), List.of("mobile", "moneypot", "monitor"),
                        List.of("mouse", "mousepad"), List.of("mouse", "mousepad"), List.of("mouse", "mousepad")));
        check(new String[]{"havana"}, "havana",
                List.of(List.of("havana"), List.of("havana"), List.of("havana"), List.of("havana"), List.of("havana"), List.of("havana")));
        check(new String[]{"abc"}, "x", List.of(List.of()));
        check(new String[]{"ab"}, "abcd", List.of(List.of("ab"), List.of("ab"), List.of(), List.of()));
        check(new String[]{"bags", "baggage", "banner", "box", "cloths"}, "bags",
                List.of(List.of("baggage", "bags", "banner"), List.of("baggage", "bags", "banner"), List.of("baggage", "bags"), List.of("bags")));
        check(new String[]{"a", "aa", "aaa", "aaaa"}, "aaa",
                List.of(List.of("a", "aa", "aaa"), List.of("aa", "aaa", "aaaa"), List.of("aaa", "aaaa")));
        Random rnd = new Random(3);
        for (int it = 0; it < 200; it++) {
            Set<String> set = new HashSet<>();
            int n = 1 + rnd.nextInt(8);
            while (set.size() < n) {
                StringBuilder sb = new StringBuilder();
                int len = 1 + rnd.nextInt(4);
                for (int i = 0; i < len; i++) sb.append((char) ('a' + rnd.nextInt(3)));
                set.add(sb.toString());
            }
            String[] p = set.toArray(new String[0]);
            StringBuilder w = new StringBuilder();
            int len = 1 + rnd.nextInt(5);
            for (int i = 0; i < len; i++) w.append((char) ('a' + rnd.nextInt(3)));
            check(p, w.toString(), brute(p, w.toString()));
        }
        System.out.println("all tests ok");
    }
}
