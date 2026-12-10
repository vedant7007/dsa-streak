import java.util.*;

public class SolutionTest {
    static int[] brute(int[] nums, int[][] ops) {
        int[] a = nums.clone();
        for (int[] op : ops)
            for (int i = 0; i < a.length; i++) if (a[i] == op[0]) { a[i] = op[1]; break; }
        return a;
    }

    static void check(int[] nums, int[][] ops, int[] exp) {
        int[] got = new Solution().arrayChange(nums.clone(), ops);
        if (!Arrays.equals(got, exp))
            throw new AssertionError(Arrays.toString(nums) + " " + Arrays.deepToString(ops) + " expected " + Arrays.toString(exp) + " got " + Arrays.toString(got));
    }

    public static void main(String[] args) {
        check(new int[]{1, 2, 4, 6}, new int[][]{{1, 3}, {4, 7}, {6, 1}}, new int[]{3, 2, 7, 1});
        check(new int[]{1, 2}, new int[][]{{1, 3}, {2, 1}, {3, 2}}, new int[]{2, 1});
        check(new int[]{5}, new int[][]{{5, 9}}, new int[]{9});
        check(new int[]{5}, new int[][]{{5, 9}, {9, 5}, {5, 1000000}}, new int[]{1000000});
        check(new int[]{1, 2, 3}, new int[][]{{3, 4}, {4, 5}, {5, 6}}, new int[]{1, 2, 6});
        Random rnd = new Random(7);
        for (int t = 0; t < 200; t++) {
            int n = 1 + rnd.nextInt(8);
            Set<Integer> cur = new LinkedHashSet<>();
            while (cur.size() < n) cur.add(1 + rnd.nextInt(30));
            int[] nums = new int[n];
            int k = 0;
            for (int x : cur) nums[k++] = x;
            int m = 1 + rnd.nextInt(10);
            int[][] ops = new int[m][];
            List<Integer> live = new ArrayList<>(cur);
            for (int j = 0; j < m; j++) {
                int from = live.get(rnd.nextInt(live.size()));
                int to;
                do { to = 1 + rnd.nextInt(30); } while (cur.contains(to));
                ops[j] = new int[]{from, to};
                cur.remove(from); cur.add(to);
                live = new ArrayList<>(cur);
            }
            check(nums, ops, brute(nums, ops));
        }
        System.out.println("all tests passed");
    }
}
