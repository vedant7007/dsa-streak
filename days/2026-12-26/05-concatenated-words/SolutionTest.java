import java.util.*;

public class SolutionTest {
    static boolean canSplit(String w, Set<String> set, int start, int parts) {
        if (start == w.length()) return parts >= 2;
        for (int e = start + 1; e <= w.length(); e++) {
            String p = w.substring(start, e);
            if (p.length() < w.length() && set.contains(p) && canSplit(w, set, e, parts + 1)) return true;
        }
        return false;
    }
    static List<String> brute(String[] words) {
        Set<String> set = new HashSet<>(Arrays.asList(words));
        List<String> res = new ArrayList<>();
        for (String w : words) if (canSplit(w, set, 0, 0)) res.add(w);
        return res;
    }
    static void check(String[] words, List<String> exp) {
        List<String> got = new ArrayList<>(new Solution().findAllConcatenatedWordsInADict(words.clone()));
        List<String> e = new ArrayList<>(exp);
        Collections.sort(got);
        Collections.sort(e);
        if (!got.equals(e)) throw new AssertionError(Arrays.toString(words) + " expected " + e + " got " + got);
    }
    public static void main(String[] args) {
        check(new String[]{"cat", "cats", "catsdogcats", "dog", "dogcatsdog", "hippopotamuses", "rat", "ratcatdogcat"},
              Arrays.asList("catsdogcats", "dogcatsdog", "ratcatdogcat"));
        check(new String[]{"cat", "dog", "catdog"}, Arrays.asList("catdog"));
        check(new String[]{"a"}, new ArrayList<>());
        check(new String[]{"a", "aa", "aaa"}, Arrays.asList("aa", "aaa"));
        check(new String[]{"ab", "cd", "abc"}, new ArrayList<>());
        check(new String[]{"x", "xyx", "y"}, Arrays.asList("xyx"));
        String[] big = new String[10000];
        big[0] = "a";
        for (int i = 1; i < big.length; i++) {
            StringBuilder sb = new StringBuilder();
            int x = i;
            while (sb.length() < 10) { sb.append((char) ('b' + x % 20)); x /= 20; if (x == 0) x = i + sb.length(); }
            big[i] = sb.toString() + "a";
        }
        Set<String> uniq = new LinkedHashSet<>(Arrays.asList(big));
        String[] bw = uniq.toArray(new String[0]);
        long t0 = System.currentTimeMillis();
        new Solution().findAllConcatenatedWordsInADict(bw);
        if (System.currentTimeMillis() - t0 > 3000) throw new AssertionError("too slow on big input");
        Random r = new Random(472);
        for (int t = 0; t < 200; t++) {
            Set<String> s = new LinkedHashSet<>();
            int m = 1 + r.nextInt(8);
            while (s.size() < m) {
                int len = 1 + r.nextInt(5);
                StringBuilder sb = new StringBuilder();
                for (int i = 0; i < len; i++) sb.append((char) ('a' + r.nextInt(2)));
                s.add(sb.toString());
            }
            String[] w = s.toArray(new String[0]);
            check(w, brute(w));
        }
        System.out.println("all tests passed");
    }
}
