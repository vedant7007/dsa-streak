import java.util.*;

public class SolutionTest {
    static boolean possible(String s) {
        int[] c = new int[26];
        int mx = 0;
        for (char ch : s.toCharArray()) mx = Math.max(mx, ++c[ch - 'a']);
        return mx <= (s.length() + 1) / 2;
    }

    static void check(String s) {
        String got = new Solution().reorganizeString(s);
        if (!possible(s)) {
            if (!got.equals("")) throw new AssertionError("s=" + s + " expected \"\" got " + got);
            return;
        }
        char[] a = s.toCharArray(), b = got.toCharArray();
        Arrays.sort(a);
        Arrays.sort(b);
        if (!Arrays.equals(a, b)) throw new AssertionError("s=" + s + " got wrong letters " + got);
        for (int i = 1; i < got.length(); i++)
            if (got.charAt(i) == got.charAt(i - 1)) throw new AssertionError("s=" + s + " adjacent equal in " + got);
    }

    static void expectEmpty(String s) {
        String got = new Solution().reorganizeString(s);
        if (!got.equals("")) throw new AssertionError("s=" + s + " expected \"\" got " + got);
    }

    public static void main(String[] args) {
        check("aab");
        if (new Solution().reorganizeString("aab").length() != 3) throw new AssertionError("aab should be possible");
        expectEmpty("aaab");
        check("a");
        expectEmpty("aa");
        check("aaabb");
        check("vvvlo");
        check("abcdefg");
        StringBuilder big = new StringBuilder();
        for (int i = 0; i < 250; i++) big.append("ab");
        check(big.toString());
        Random r = new Random(5);
        for (int t = 0; t < 200; t++) {
            int n = 1 + r.nextInt(12);
            StringBuilder s = new StringBuilder();
            for (int i = 0; i < n; i++) s.append((char) ('a' + r.nextInt(3)));
            check(s.toString());
        }
        System.out.println("all tests ok");
    }
}
