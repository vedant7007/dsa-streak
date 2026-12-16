import java.util.*;

public class SolutionTest {
    static String brute(String[] a) {
        String best = "";
        for (int len = 0; len <= a[0].length(); len++) {
            String p = a[0].substring(0, len);
            boolean ok = true;
            for (String s : a) if (!s.startsWith(p)) ok = false;
            if (ok) best = p;
        }
        return best;
    }
    static void check(String[] a, String exp) {
        String got = new Solution().longestCommonPrefix(a.clone());
        if (!got.equals(exp)) throw new AssertionError("strs=" + Arrays.toString(a) + " expected \"" + exp + "\" got \"" + got + "\"");
    }
    public static void main(String[] args) {
        check(new String[]{"flower", "flow", "flight"}, "fl");
        check(new String[]{"dog", "racecar", "car"}, "");
        check(new String[]{"alone"}, "alone");
        check(new String[]{""}, "");
        check(new String[]{"abc", ""}, "");
        check(new String[]{"same", "same", "same"}, "same");
        check(new String[]{"ab", "abc", "abcd"}, "ab");
        check(new String[]{"abcd", "abc", "ab"}, "ab");
        Random rnd = new Random(14);
        for (int t = 0; t < 200; t++) {
            int n = 1 + rnd.nextInt(5);
            String[] a = new String[n];
            for (int i = 0; i < n; i++) {
                StringBuilder sb = new StringBuilder();
                int len = rnd.nextInt(5);
                for (int k = 0; k < len; k++) sb.append((char) ('a' + rnd.nextInt(2)));
                a[i] = sb.toString();
            }
            check(a, brute(a));
        }
        System.out.println("all tests ok");
    }
}
