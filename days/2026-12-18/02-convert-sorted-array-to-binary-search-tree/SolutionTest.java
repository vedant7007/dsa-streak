import java.util.*;

public class SolutionTest {
    static void check(int[] nums) {
        TreeNode root = new Solution().sortedArrayToBST(nums);
        List<Integer> in = new ArrayList<>();
        Support.inorder(root, in);
        List<Integer> exp = new ArrayList<>();
        for (int x : nums) exp.add(x);
        if (!in.equals(exp)) throw new AssertionError("inorder mismatch for " + Arrays.toString(nums) + " got " + in);
        if (Support.balancedHeight(root) < 0) throw new AssertionError("not height-balanced for " + Arrays.toString(nums));
    }
    public static void main(String[] args) {
        check(new int[]{-10, -3, 0, 5, 9});
        check(new int[]{1, 3});
        check(new int[]{7});
        check(new int[]{-10000, 10000});
        int[] big = new int[10000];
        for (int i = 0; i < big.length; i++) big[i] = i - 5000;
        check(big);
        Random rnd = new Random(108);
        for (int t = 0; t < 200; t++) {
            int n = 1 + rnd.nextInt(40);
            TreeSet<Integer> s = new TreeSet<>();
            while (s.size() < n) s.add(rnd.nextInt(20001) - 10000);
            int[] a = new int[n];
            int i = 0;
            for (int x : s) a[i++] = x;
            check(a);
        }
        System.out.println("all tests ok");
    }
}
