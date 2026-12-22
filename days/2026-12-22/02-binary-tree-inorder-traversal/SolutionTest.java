import java.util.*;

public class SolutionTest {
    static void rec(TreeNode t, List<Integer> out) {
        if (t == null) return;
        rec(t.left, out); out.add(t.val); rec(t.right, out);
    }
    static void check(Integer[] a, List<Integer> exp) {
        List<Integer> got = new Solution().inorderTraversal(Support.build(a));
        if (!got.equals(exp)) throw new AssertionError(Arrays.toString(a) + " expected " + exp + " got " + got);
    }
    public static void main(String[] args) {
        check(new Integer[]{1, null, 2, 3}, List.of(1, 3, 2));
        check(new Integer[]{1, 2, 3, 4, 5, null, 8, null, null, 6, 7, 9}, List.of(4, 2, 6, 5, 7, 1, 3, 9, 8));
        check(new Integer[]{}, List.of());
        check(new Integer[]{1}, List.of(1));
        check(new Integer[]{3, 2, null, 1}, List.of(1, 2, 3));
        check(new Integer[]{1, null, 2, null, 3}, List.of(1, 2, 3));
        check(new Integer[]{-100, -100, 100}, List.of(-100, -100, 100));
        Random r = new Random(94);
        for (int t = 0; t < 200; t++) {
            int n = r.nextInt(30);
            Integer[] a = new Integer[n];
            for (int i = 0; i < n; i++) a[i] = (i > 0 && r.nextInt(4) == 0) ? null : r.nextInt(201) - 100;
            List<Integer> exp = new ArrayList<>();
            rec(Support.build(a), exp);
            check(a, exp);
        }
        System.out.println("all tests passed");
    }
}
