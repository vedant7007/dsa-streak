import java.util.*;

public class SolutionTest {
    static void check(boolean exp, String s, String t) {
        boolean got = new Solution().backspaceCompare(s, t);
        if (exp != got) throw new AssertionError("s=" + s + " t=" + t + ": expected " + exp + " got " + got);
    }

    static String build(String s) {
        StringBuilder sb = new StringBuilder();
        for (char c : s.toCharArray()) {
            if (c == '#') { if (sb.length() > 0) sb.deleteCharAt(sb.length() - 1); }
            else sb.append(c);
        }
        return sb.toString();
    }

    public static void main(String[] args) {
        check(true, "ab#c", "ad#c");
        check(true, "ab##", "c#d#");
        check(false, "a#c", "b");
        check(true, "#", "a#");
        check(true, "a##b", "b");
        check(false, "a", "aa#a");
        check(true, "bxj##tw", "bxo#j##tw");
        check(false, "abc", "ab");
        Random rnd = new Random(3);
        for (int it = 0; it < 200; it++) {
            String a = gen(rnd), b = gen(rnd);
            check(build(a).equals(build(b)), a, b);
        }
        System.out.println("all tests passed");
    }

    static String gen(Random rnd) {
        int len = 1 + rnd.nextInt(8);
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < len; i++) sb.append("ab#".charAt(rnd.nextInt(3)));
        return sb.toString();
    }
}
