import java.util.*;

public class SolutionTest {
    static int brute(String s) {
        TreeSet<Integer> set = new TreeSet<>();
        for (char c : s.toCharArray()) if (Character.isDigit(c)) set.add(c - '0');
        if (set.size() < 2) return -1;
        set.pollLast();
        return set.last();
    }

    static void check(String s, int exp) {
        int got = new Solution().secondHighest(s);
        if (got != exp) throw new AssertionError("s=" + s + " expected " + exp + " got " + got);
    }

    public static void main(String[] args) {
        check("dfa12321afd", 2);
        check("abc1111", -1);
        check("a", -1);
        check("7", -1);
        check("abcdef", -1);
        check("90", 0);
        check("09", 0);
        check("ck077", 0);
        check("9999888", 8);
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < 500; i++) sb.append((char) ('0' + i % 10));
        check(sb.toString(), 8);
        Random rnd = new Random(1796);
        String al = "abcxyz0123456789";
        for (int it = 0; it < 200; it++) {
            int n = 1 + rnd.nextInt(15);
            StringBuilder t = new StringBuilder();
            for (int i = 0; i < n; i++) t.append(al.charAt(rnd.nextInt(al.length())));
            check(t.toString(), brute(t.toString()));
        }
        System.out.println("all tests ok");
    }
}
