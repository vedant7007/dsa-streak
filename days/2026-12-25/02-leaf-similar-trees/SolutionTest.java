import java.util.*;

public class SolutionTest {
    static void check(Integer[] a, Integer[] b, boolean exp) {
        boolean got = new Solution().leafSimilar(Support.build(a), Support.build(b));
        if (got != exp) throw new AssertionError(Arrays.toString(a) + " vs " + Arrays.toString(b) + " expected " + exp + " got " + got);
    }
    static void leaves(TreeNode t, List<Integer> out) {
        Deque<TreeNode> st = new ArrayDeque<>();
        if (t != null) st.push(t);
        while (!st.isEmpty()) {
            TreeNode c = st.pop();
            if (c.left == null && c.right == null) out.add(c.val);
            if (c.right != null) st.push(c.right);
            if (c.left != null) st.push(c.left);
        }
    }
    static Integer[] rand(Random r) {
        int n = 1 + r.nextInt(9);
        Integer[] a = new Integer[n];
        a[0] = r.nextInt(3);
        for (int i = 1; i < n; i++) a[i] = r.nextInt(4) == 0 ? null : r.nextInt(3);
        return a;
    }
    public static void main(String[] args) {
        check(new Integer[]{3,5,1,6,2,9,8,null,null,7,4}, new Integer[]{3,5,1,6,7,4,2,null,null,null,null,null,null,9,8}, true);
        check(new Integer[]{1,2,3}, new Integer[]{1,3,2}, false);
        check(new Integer[]{1}, new Integer[]{1}, true);
        check(new Integer[]{1}, new Integer[]{2}, false);
        check(new Integer[]{5,1}, new Integer[]{9,null,1}, true);
        check(new Integer[]{1,2,2}, new Integer[]{0,2}, false);
        check(new Integer[]{0,200,200}, new Integer[]{7,200,200}, true);
        Random r = new Random(872);
        for (int t = 0; t < 200; t++) {
            Integer[] a = rand(r), b = rand(r);
            List<Integer> la = new ArrayList<>(), lb = new ArrayList<>();
            leaves(Support.build(a), la);
            leaves(Support.build(b), lb);
            check(a, b, la.equals(lb));
            check(a, a, true);
        }
        System.out.println("all tests passed");
    }
}
