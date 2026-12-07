import java.util.*;

public class SolutionTest {
    static void check(String s, int exp) {
        int got = new Solution().minimumBuckets(s);
        if (got != exp) throw new AssertionError("minimumBuckets(\"" + s + "\") expected " + exp + " got " + got);
    }

    // brute force: try every subset of empty cells
    static int brute(String s) {
        int n = s.length();
        List<Integer> dots = new ArrayList<>();
        for (int i = 0; i < n; i++) if (s.charAt(i) == '.') dots.add(i);
        int best = -1;
        for (int mask = 0; mask < (1 << dots.size()); mask++) {
            boolean[] b = new boolean[n];
            for (int k = 0; k < dots.size(); k++) if ((mask >> k & 1) == 1) b[dots.get(k)] = true;
            boolean ok = true;
            for (int i = 0; i < n && ok; i++) {
                if (s.charAt(i) == 'H' && !((i > 0 && b[i - 1]) || (i + 1 < n && b[i + 1]))) ok = false;
            }
            if (ok) {
                int c = Integer.bitCount(mask);
                if (best == -1 || c < best) best = c;
            }
        }
        return best;
    }

    public static void main(String[] args) {
        check("H..H", 2);
        check(".H.H.", 1);
        check(".HHH.", -1);
        check("H", -1);
        check(".", 0);
        check("H.", 1);
        check(".H", 1);
        check("HH", -1);
        check("H.H.H", 2);
        check("....", 0);
        StringBuilder big = new StringBuilder();
        for (int i = 0; i < 50000; i++) big.append("H.");
        check(big.toString(), 25000);
        Random rnd = new Random(7);
        for (int t = 0; t < 200; t++) {
            int n = 1 + rnd.nextInt(12);
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < n; i++) sb.append(rnd.nextBoolean() ? 'H' : '.');
            String s = sb.toString();
            check(s, brute(s));
        }
        System.out.println("All tests passed");
    }
}
