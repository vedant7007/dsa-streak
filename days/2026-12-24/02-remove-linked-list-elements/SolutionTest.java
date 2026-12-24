import java.util.*;

public class SolutionTest {
    static void check(int[] a, int val, List<Integer> exp) {
        List<Integer> got = Support.toList(new Solution().removeElements(Support.build(a), val));
        if (!got.equals(exp)) throw new AssertionError(Arrays.toString(a) + " val=" + val + " expected " + exp + " got " + got);
    }
    public static void main(String[] args) {
        check(new int[]{1, 2, 6, 3, 4, 5, 6}, 6, List.of(1, 2, 3, 4, 5));
        check(new int[]{}, 1, List.of());
        check(new int[]{7, 7, 7, 7}, 7, List.of());
        check(new int[]{1}, 1, List.of());
        check(new int[]{1}, 2, List.of(1));
        check(new int[]{2, 2, 1, 2, 2}, 2, List.of(1));
        check(new int[]{1, 2, 3}, 0, List.of(1, 2, 3));
        Random r = new Random(203);
        for (int t = 0; t < 200; t++) {
            int n = r.nextInt(12);
            int[] a = new int[n];
            List<Integer> exp = new ArrayList<>();
            int v = 1 + r.nextInt(3);
            for (int i = 0; i < n; i++) { a[i] = 1 + r.nextInt(3); if (a[i] != v) exp.add(a[i]); }
            check(a, v, exp);
        }
        System.out.println("all tests passed");
    }
}
