import java.util.*;

public class SolutionTest {
    static int pos;
    static String parse(String s) {
        StringBuilder sb = new StringBuilder();
        while (pos < s.length() && s.charAt(pos) != ']') {
            char c = s.charAt(pos);
            if (Character.isDigit(c)) {
                int k = 0;
                while (Character.isDigit(s.charAt(pos))) k = k * 10 + (s.charAt(pos++) - '0');
                pos++;
                String inner = parse(s);
                pos++;
                for (int i = 0; i < k; i++) sb.append(inner);
            } else {
                sb.append(c);
                pos++;
            }
        }
        return sb.toString();
    }
    static String brute(String s) {
        pos = 0;
        return parse(s);
    }
    static String gen(Random rnd, int depth) {
        StringBuilder sb = new StringBuilder();
        int parts = 1 + rnd.nextInt(3);
        for (int p = 0; p < parts; p++) {
            if (depth > 0 && rnd.nextBoolean()) {
                sb.append(1 + rnd.nextInt(12)).append('[').append(gen(rnd, depth - 1)).append(']');
            } else {
                int len = 1 + rnd.nextInt(2);
                for (int i = 0; i < len; i++) sb.append((char) ('a' + rnd.nextInt(3)));
            }
        }
        return sb.toString();
    }
    static void check(String s, String exp) {
        String got = new Solution().decodeString(s);
        if (!got.equals(exp)) throw new AssertionError("s=" + s + " expected " + exp + " got " + got);
    }
    public static void main(String[] args) {
        check("3[a]2[bc]", "aaabcbc");
        check("3[a2[c]]", "accaccacc");
        check("2[abc]3[cd]ef", "abcabccdcdcdef");
        check("a", "a");
        check("abc", "abc");
        check("10[x]", "xxxxxxxxxx");
        check("1[1[1[z]]]", "z");
        check("2[a]2[a]", "aaaa");
        check("300[a]", "a".repeat(300));
        Random rnd = new Random(3);
        for (int t = 0; t < 200; t++) {
            String s = gen(rnd, 3);
            check(s, brute(s));
        }
        System.out.println("all tests passed");
    }
}
