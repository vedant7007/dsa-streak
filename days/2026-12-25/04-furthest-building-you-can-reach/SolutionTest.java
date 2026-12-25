import java.util.*;

public class SolutionTest {
    static int best;
    static void go(int[] h, int i, int b, int l) {
        best = Math.max(best, i);
        if (i == h.length - 1) return;
        int d = h[i + 1] - h[i];
        if (d <= 0) { go(h, i + 1, b, l); return; }
        if (b >= d) go(h, i + 1, b - d, l);
        if (l > 0) go(h, i + 1, b, l - 1);
    }
    static int brute(int[] h, int b, int l) { best = 0; go(h, 0, b, l); return best; }
    static void check(int[] h, int b, int l, int exp) {
        int got = new Solution().furthestBuilding(h.clone(), b, l);
        if (got != exp) throw new AssertionError(Arrays.toString(h) + " bricks=" + b + " ladders=" + l + " expected " + exp + " got " + got);
    }
    public static void main(String[] args) {
        check(new int[]{4, 2, 7, 6, 9, 14, 12}, 5, 1, 4);
        check(new int[]{4, 12, 2, 7, 3, 18, 20, 3, 19}, 10, 2, 7);
        check(new int[]{14, 3, 19, 3}, 17, 0, 3);
        check(new int[]{5}, 0, 0, 0);
        check(new int[]{1, 2}, 0, 0, 0);
        check(new int[]{1, 2}, 0, 1, 1);
        check(new int[]{3, 3, 3, 3}, 0, 0, 3);
        check(new int[]{1, 1000000, 1}, 1000000000, 0, 2);
        int[] big = new int[100000];
        for (int i = 0; i < big.length; i++) big[i] = i + 1;
        check(big, 0, 100000, 99999);
        check(big, 50, 0, 50);
        Random r = new Random(1642);
        for (int t = 0; t < 200; t++) {
            int n = 1 + r.nextInt(10);
            int[] h = new int[n];
            for (int i = 0; i < n; i++) h[i] = 1 + r.nextInt(10);
            int b = r.nextInt(15), l = r.nextInt(3);
            check(h, b, l, brute(h, b, l));
        }
        System.out.println("all tests passed");
    }
}
