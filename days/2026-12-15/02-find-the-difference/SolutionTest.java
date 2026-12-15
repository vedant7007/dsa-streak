import java.util.*;

public class SolutionTest {
    static void check(String s, String t, char exp) {
        char got = new Solution().findTheDifference(s, t);
        if (got != exp) throw new AssertionError("s=" + s + " t=" + t + " expected " + exp + " got " + got);
    }
    public static void main(String[] args) {
        check("abcd", "abcde", 'e');
        check("", "y", 'y');
        check("a", "aa", 'a');
        check("aabb", "babab", 'b');
        check("zzz", "zzzz", 'z');
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < 1000; i++) sb.append((char) ('a' + i % 26));
        check(sb.toString(), "q" + sb, 'q');
        Random rnd = new Random(2);
        for (int k = 0; k < 200; k++) {
            int n = rnd.nextInt(12);
            StringBuilder a = new StringBuilder();
            for (int i = 0; i < n; i++) a.append((char) ('a' + rnd.nextInt(4)));
            char add = (char) ('a' + rnd.nextInt(4));
            List<Character> l = new ArrayList<>();
            for (char c : a.toString().toCharArray()) l.add(c);
            l.add(add);
            Collections.shuffle(l, rnd);
            StringBuilder b = new StringBuilder();
            for (char c : l) b.append(c);
            check(a.toString(), b.toString(), add);
        }
        System.out.println("all tests ok");
    }
}
