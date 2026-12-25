import java.util.*;

public class SolutionTest {
    static List<TreeNode> nodes;
    static Map<TreeNode, TreeNode> par;
    static void collect(TreeNode t, TreeNode p) {
        if (t == null) return;
        nodes.add(t); par.put(t, p);
        collect(t.left, t); collect(t.right, t);
    }
    static int brute(TreeNode root) {
        nodes = new ArrayList<>(); par = new HashMap<>();
        collect(root, null);
        int n = nodes.size(), best = n;
        for (int mask = 0; mask < (1 << n); mask++) {
            int c = Integer.bitCount(mask);
            if (c >= best) continue;
            Set<TreeNode> cam = new HashSet<>();
            for (int i = 0; i < n; i++) if ((mask >> i & 1) == 1) cam.add(nodes.get(i));
            boolean ok = true;
            for (TreeNode x : nodes) {
                if (cam.contains(x) || cam.contains(par.get(x)) || (x.left != null && cam.contains(x.left)) || (x.right != null && cam.contains(x.right))) continue;
                ok = false; break;
            }
            if (ok) best = c;
        }
        return best;
    }
    static void check(Integer[] a, int exp) {
        int got = new Solution().minCameraCover(Support.build(a));
        if (got != exp) throw new AssertionError(Arrays.toString(a) + " expected " + exp + " got " + got);
    }
    public static void main(String[] args) {
        check(new Integer[]{0,0,null,0,0}, 1);
        check(new Integer[]{0,0,null,0,null,0,null,null,0}, 2);
        check(new Integer[]{0}, 1);
        check(new Integer[]{0,0}, 1);
        check(new Integer[]{0,0,0}, 1);
        check(new Integer[]{0,0,0,0,0,0,0}, 2);
        check(new Integer[]{0,null,0,null,0,null,0}, 2);
        Integer[] chain = new Integer[1999];
        for (int i = 0; i < chain.length; i++) chain[i] = i % 2 == 0 ? 0 : null;
        check(chain, 334);
        Random r = new Random(968);
        for (int t = 0; t < 200; t++) {
            int n = 1 + r.nextInt(13);
            Integer[] a = new Integer[n];
            a[0] = 0;
            for (int i = 1; i < n; i++) a[i] = r.nextInt(3) == 0 ? null : 0;
            check(a, brute(Support.build(a)));
        }
        System.out.println("all tests passed");
    }
}
