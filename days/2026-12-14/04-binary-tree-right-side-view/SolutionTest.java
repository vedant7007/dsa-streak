import java.util.*;

public class SolutionTest {
    static List<Integer> brute(TreeNode root) {
        List<Integer> res = new ArrayList<>();
        if (root == null) return res;
        Queue<TreeNode> q = new LinkedList<>();
        q.add(root);
        while (!q.isEmpty()) {
            int sz = q.size();
            TreeNode last = null;
            for (int i = 0; i < sz; i++) {
                last = q.poll();
                if (last.left != null) q.add(last.left);
                if (last.right != null) q.add(last.right);
            }
            res.add(last.val);
        }
        return res;
    }
    static TreeNode rand(Random rnd, int depth) {
        if (depth == 0 || rnd.nextInt(4) == 0) return null;
        TreeNode t = new TreeNode(rnd.nextInt(201) - 100);
        t.left = rand(rnd, depth - 1);
        t.right = rand(rnd, depth - 1);
        return t;
    }
    static void check(Integer[] a, List<Integer> exp) {
        List<Integer> got = new Solution().rightSideView(Support.build(a));
        if (!got.equals(exp)) throw new AssertionError("tree=" + Arrays.toString(a) + " expected " + exp + " got " + got);
    }
    public static void main(String[] args) {
        check(new Integer[]{1, 2, 3, null, 5, null, 4}, List.of(1, 3, 4));
        check(new Integer[]{1, 2, 3, 4, null, null, null, 5}, List.of(1, 3, 4, 5));
        check(new Integer[]{1, null, 3}, List.of(1, 3));
        check(new Integer[]{}, List.of());
        check(new Integer[]{-7}, List.of(-7));
        check(new Integer[]{1, 2, null, 3, null, 4}, List.of(1, 2, 3, 4));
        check(new Integer[]{2, 2, 2, 2, 2}, List.of(2, 2, 2));
        Random rnd = new Random(9);
        for (int t = 0; t < 200; t++) {
            TreeNode r = rand(rnd, 6);
            List<Integer> exp = brute(r), got = new Solution().rightSideView(r);
            if (!got.equals(exp)) throw new AssertionError("random expected " + exp + " got " + got);
        }
        System.out.println("all tests ok");
    }
}
