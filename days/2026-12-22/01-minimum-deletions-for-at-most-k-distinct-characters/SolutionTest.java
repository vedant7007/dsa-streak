import java.util.*;

public class SolutionTest {
    static void check(String s, int k, int exp) {
        int got = new Solution().minDeletion(s, k);
        if (got != exp) throw new AssertionError("s=" + s + " k=" + k + " expected " + exp + " got " + got);
    }
    static int bruteSmall(String s, int k) {
        Set<Character> set = new TreeSet<>();
        for (char c : s.toCharArray()) set.add(c);
        List<Character> ch = new ArrayList<>(set);
        int m = ch.size(), best = Integer.MAX_VALUE;
        for (int mask = 0; mask < (1 << m); mask++) {
            if (Integer.bitCount(mask) > k) continue;
            int del = 0;
            for (char c : s.toCharArray()) if ((mask >> ch.indexOf(c) & 1) == 0) del++;
            best = Math.min(best, del);
        }
        return best;
    }
    public static void main(String[] args) {
        check("abc", 2, 1);
        check("aabb", 2, 0);
        check("yyyzz", 1, 2);
        check("a", 1, 0);
        check("abcdefghijklmnop", 16, 0);
        check("abcdefghijklmnop", 1, 15);
        check("aaaaaaaaaaaaaaaa", 1, 0);
        check("aabbbc", 1, 3);
        Random r = new Random(22);
        for (int t = 0; t < 200; t++) {
            int n = 1 + r.nextInt(16), k = 1 + r.nextInt(16);
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < n; i++) sb.append((char) ('a' + r.nextInt(6)));
            String s = sb.toString();
            check(s, k, bruteSmall(s, k));
        }
        System.out.println("all tests passed");
    }
}
