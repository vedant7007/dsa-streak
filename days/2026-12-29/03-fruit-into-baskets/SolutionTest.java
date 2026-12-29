import java.util.*;

public class SolutionTest {
    static void check(int exp, int[] f) {
        int got = new Solution().totalFruit(f);
        if (exp != got) throw new AssertionError(Arrays.toString(f) + ": expected " + exp + " got " + got);
    }

    static int brute(int[] f) {
        int best = 0;
        for (int i = 0; i < f.length; i++) {
            Set<Integer> s = new HashSet<>();
            for (int j = i; j < f.length; j++) {
                s.add(f[j]);
                if (s.size() > 2) break;
                best = Math.max(best, j - i + 1);
            }
        }
        return best;
    }

    public static void main(String[] args) {
        check(3, new int[]{1, 2, 1});
        check(3, new int[]{0, 1, 2, 2});
        check(4, new int[]{1, 2, 3, 2, 2});
        check(1, new int[]{0});
        check(5, new int[]{0, 0, 0, 0, 0});
        check(5, new int[]{3, 3, 3, 1, 2, 1, 1, 2, 3, 3, 4});
        int[] big = new int[100000];
        for (int i = 0; i < big.length; i++) big[i] = i % 2;
        check(100000, big);
        Random rnd = new Random(5);
        for (int it = 0; it < 200; it++) {
            int n = 1 + rnd.nextInt(10);
            int[] f = new int[n];
            for (int i = 0; i < n; i++) f[i] = rnd.nextInt(Math.min(n, 4));
            check(brute(f), f);
        }
        System.out.println("all tests passed");
    }
}
