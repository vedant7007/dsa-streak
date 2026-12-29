import java.util.*;

public class SolutionTest {
    static void check(int exp, int got, String msg) {
        if (exp != got) throw new AssertionError(msg + ": expected " + exp + " got " + got);
    }

    static int best;

    static void brute(int n, int[] pre, int[] score, int mask, int pos, int sum) {
        if (mask == (1 << n) - 1) { best = Math.max(best, sum); return; }
        for (int i = 0; i < n; i++)
            if ((mask >> i & 1) == 0 && (pre[i] & mask) == pre[i])
                brute(n, pre, score, mask | 1 << i, pos + 1, sum + score[i] * pos);
    }

    public static void main(String[] args) {
        check(8, new Solution().maxProfit(2, new int[][]{{0, 1}}, new int[]{2, 3}), "ex1");
        check(25, new Solution().maxProfit(3, new int[][]{{0, 1}, {0, 2}}, new int[]{1, 6, 3}), "ex2");
        check(7, new Solution().maxProfit(1, new int[][]{}, new int[]{7}), "single node");
        check(1 * 1 + 2 * 2 + 3 * 3, new Solution().maxProfit(3, new int[][]{}, new int[]{3, 1, 2}), "no edges sorts ascending");
        check(5 * 1 + 1 * 2 + 1 * 3, new Solution().maxProfit(3, new int[][]{{0, 1}, {1, 2}}, new int[]{5, 1, 1}), "chain forced order");
        int[] big = new int[22];
        Arrays.fill(big, 100000);
        check(100000 * 253, new Solution().maxProfit(22, new int[][]{}, big), "max size no edges");
        Random rnd = new Random(7);
        for (int it = 0; it < 200; it++) {
            int n = 1 + rnd.nextInt(7);
            int[] perm = new int[n];
            for (int i = 0; i < n; i++) perm[i] = i;
            for (int i = n - 1; i > 0; i--) { int j = rnd.nextInt(i + 1); int x = perm[i]; perm[i] = perm[j]; perm[j] = x; }
            List<int[]> es = new ArrayList<>();
            int[] pre = new int[n];
            for (int a = 0; a < n; a++) for (int b = a + 1; b < n; b++)
                if (rnd.nextInt(3) == 0) { es.add(new int[]{perm[a], perm[b]}); pre[perm[b]] |= 1 << perm[a]; }
            int[] score = new int[n];
            for (int i = 0; i < n; i++) score[i] = 1 + rnd.nextInt(20);
            best = 0;
            brute(n, pre, score, 0, 1, 0);
            check(best, new Solution().maxProfit(n, es.toArray(new int[0][]), score), "random " + it);
        }
        System.out.println("all tests passed");
    }
}
