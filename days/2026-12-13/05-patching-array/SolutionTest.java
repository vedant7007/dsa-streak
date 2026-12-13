import java.util.*;

public class SolutionTest {
    static void check(int[] nums, int n, int exp) {
        int got = new Solution().minPatches(nums, n);
        if (got != exp) throw new AssertionError(Arrays.toString(nums) + " n=" + n + " expected " + exp + " got " + got);
    }

    static boolean covers(List<Integer> a, int n) {
        boolean[] can = new boolean[n + 1];
        can[0] = true;
        for (int x : a)
            for (int s = n; s >= x; s--) if (can[s - x]) can[s] = true;
        for (int s = 1; s <= n; s++) if (!can[s]) return false;
        return true;
    }

    static int brute(int[] nums, int n) {
        List<Integer> base = new ArrayList<>();
        for (int x : nums) if (x <= n) base.add(x);
        for (int k = 0; k <= 6; k++) {
            if (tryK(base, n, k, 1)) return k;
        }
        return -1;
    }

    static boolean tryK(List<Integer> cur, int n, int k, int from) {
        if (k == 0) return covers(cur, n);
        for (int v = from; v <= n; v++) {
            cur.add(v);
            boolean ok = tryK(cur, n, k - 1, v);
            cur.remove(cur.size() - 1);
            if (ok) return true;
        }
        return false;
    }

    public static void main(String[] args) {
        check(new int[]{1, 3}, 6, 1);
        check(new int[]{1, 5, 10}, 20, 2);
        check(new int[]{1, 2, 2}, 5, 0);
        check(new int[]{1}, 1, 0);
        check(new int[]{2}, 1, 1);
        check(new int[]{1, 2, 31, 33}, Integer.MAX_VALUE, 28);
        check(new int[]{10000}, 1, 1);
        Random r = new Random(9);
        for (int t = 0; t < 200; t++) {
            int len = 1 + r.nextInt(4);
            int[] a = new int[len];
            for (int i = 0; i < len; i++) a[i] = 1 + r.nextInt(8);
            Arrays.sort(a);
            int n = 1 + r.nextInt(20);
            check(a, n, brute(a, n));
        }
        System.out.println("all tests ok");
    }
}
