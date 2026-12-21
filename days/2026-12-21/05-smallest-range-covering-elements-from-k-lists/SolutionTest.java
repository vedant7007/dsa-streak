import java.util.*;

public class SolutionTest {
    static int[] brute(List<List<Integer>> nums) {
        List<Integer> vals = new ArrayList<>();
        for (List<Integer> l : nums) vals.addAll(l);
        int[] best = null;
        for (int a : vals) for (int b : vals) {
            if (a > b) continue;
            boolean ok = true;
            for (List<Integer> l : nums) {
                boolean hit = false;
                for (int x : l) if (x >= a && x <= b) { hit = true; break; }
                if (!hit) { ok = false; break; }
            }
            if (!ok) continue;
            if (best == null || b - a < best[1] - best[0] || (b - a == best[1] - best[0] && a < best[0])) best = new int[]{a, b};
        }
        return best;
    }
    static List<List<Integer>> of(int[][] a) {
        List<List<Integer>> res = new ArrayList<>();
        for (int[] row : a) {
            List<Integer> l = new ArrayList<>();
            for (int x : row) l.add(x);
            res.add(l);
        }
        return res;
    }
    static void check(List<List<Integer>> nums, int[] exp) {
        int[] got = new Solution().smallestRange(nums);
        if (!Arrays.equals(got, exp)) throw new AssertionError(nums + " expected " + Arrays.toString(exp) + " got " + Arrays.toString(got));
    }
    public static void main(String[] args) {
        check(of(new int[][]{{4, 10, 15, 24, 26}, {0, 9, 12, 20}, {5, 18, 22, 30}}), new int[]{20, 24});
        check(of(new int[][]{{1, 2, 3}, {1, 2, 3}, {1, 2, 3}}), new int[]{1, 1});
        check(of(new int[][]{{5}}), new int[]{5, 5});
        check(of(new int[][]{{1, 3, 5}}), new int[]{1, 1});
        check(of(new int[][]{{-100000}, {100000}}), new int[]{-100000, 100000});
        check(of(new int[][]{{1, 10}, {2, 11}}), new int[]{1, 2});
        check(of(new int[][]{{-5, -5, 0}, {-5, 3}}), new int[]{-5, -5});
        Random r = new Random(632);
        for (int t = 0; t < 200; t++) {
            int k = 1 + r.nextInt(4);
            List<List<Integer>> nums = new ArrayList<>();
            for (int i = 0; i < k; i++) {
                int len = 1 + r.nextInt(5);
                List<Integer> l = new ArrayList<>();
                for (int j = 0; j < len; j++) l.add(r.nextInt(21) - 10);
                Collections.sort(l);
                nums.add(l);
            }
            check(nums, brute(nums));
        }
        System.out.println("all tests passed");
    }
}
