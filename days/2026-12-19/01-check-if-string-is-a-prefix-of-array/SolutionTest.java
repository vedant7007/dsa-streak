import java.util.*;

public class SolutionTest {
    static boolean brute(String s, String[] words) {
        StringBuilder sb = new StringBuilder();
        for (String w : words) {
            sb.append(w);
            if (sb.toString().equals(s)) return true;
        }
        return false;
    }
    static void check(String s, String[] w, boolean exp) {
        boolean got = new Solution().isPrefixString(s, w);
        if (got != exp) throw new AssertionError("s=" + s + " words=" + Arrays.toString(w) + " expected " + exp + " got " + got);
    }
    public static void main(String[] args) {
        check("iloveleetcode", new String[]{"i", "love", "leetcode", "apples"}, true);
        check("iloveleetcode", new String[]{"apples", "i", "love", "leetcode"}, false);
        check("a", new String[]{"a"}, true);
        check("a", new String[]{"aa"}, false);
        check("ab", new String[]{"a"}, false);
        check("ccccccccc", new String[]{"c", "cc"}, false);
        check("aaa", new String[]{"a", "a", "a", "a"}, true);
        check("abc", new String[]{"ab", "cd"}, false);
        Random rnd = new Random(1961);
        for (int t = 0; t < 200; t++) {
            int m = 1 + rnd.nextInt(5);
            String[] w = new String[m];
            for (int j = 0; j < m; j++) {
                int len = 1 + rnd.nextInt(3);
                StringBuilder sb = new StringBuilder();
                for (int k = 0; k < len; k++) sb.append((char) ('a' + rnd.nextInt(2)));
                w[j] = sb.toString();
            }
            int len = 1 + rnd.nextInt(8);
            StringBuilder sb = new StringBuilder();
            for (int k = 0; k < len; k++) sb.append((char) ('a' + rnd.nextInt(2)));
            String s = sb.toString();
            check(s, w, brute(s, w));
        }
        System.out.println("all tests ok");
    }
}
