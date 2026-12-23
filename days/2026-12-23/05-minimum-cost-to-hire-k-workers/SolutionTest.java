import java.util.*;

public class SolutionTest {
    static double best;
    static void rec(int[] q, int[] w, int k, int i, List<Integer> pick) {
        if (pick.size() == k) {
            double ratio = 0; int s = 0;
            for (int x : pick) { ratio = Math.max(ratio, (double) w[x] / q[x]); s += q[x]; }
            best = Math.min(best, ratio * s);
            return;
        }
        if (i == q.length) return;
        pick.add(i); rec(q, w, k, i + 1, pick); pick.remove(pick.size() - 1);
        rec(q, w, k, i + 1, pick);
    }
    static double brute(int[] q, int[] w, int k) {
        best = Double.MAX_VALUE;
        rec(q, w, k, 0, new ArrayList<>());
        return best;
    }
    static void check(int[] q, int[] w, int k, double exp) {
        double got = new Solution().mincostToHireWorkers(q, w, k);
        if (Math.abs(got - exp) > 1e-5) throw new AssertionError(Arrays.toString(q) + " " + Arrays.toString(w) + " k=" + k + " expected " + exp + " got " + got);
    }
    public static void main(String[] args) {
        check(new int[]{10, 20, 5}, new int[]{70, 50, 30}, 2, 105.0);
        check(new int[]{3, 1, 10, 10, 1}, new int[]{4, 8, 2, 2, 7}, 3, 30.666666666666668);
        check(new int[]{5}, new int[]{7}, 1, 7.0);
        check(new int[]{4, 4, 4}, new int[]{8, 8, 8}, 3, 24.0);
        check(new int[]{1, 2, 3}, new int[]{9, 1, 1}, 1, 1.0);
        int n = 10000;
        int[] q = new int[n], w = new int[n];
        Arrays.fill(q, 10000); Arrays.fill(w, 10000);
        check(q, w, n, 1e8);
        Random r = new Random(857);
        for (int t = 0; t < 200; t++) {
            int m = 1 + r.nextInt(9);
            int[] a = new int[m], b = new int[m];
            for (int i = 0; i < m; i++) { a[i] = 1 + r.nextInt(20); b[i] = 1 + r.nextInt(50); }
            int k = 1 + r.nextInt(m);
            check(a, b, k, brute(a, b, k));
        }
        System.out.println("all tests passed");
    }
}
