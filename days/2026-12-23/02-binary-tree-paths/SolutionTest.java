import java.util.*;

public class SolutionTest {
    static void brute(TreeNode t, List<Integer> cur, List<String> out) {
        if (t == null) return;
        cur.add(t.val);
        if (t.left == null && t.right == null) {
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < cur.size(); i++) { if (i > 0) sb.append("->"); sb.append(cur.get(i)); }
            out.add(sb.toString());
        } else {
            brute(t.left, cur, out); brute(t.right, cur, out);
        }
        cur.remove(cur.size() - 1);
    }
    static void check(Integer[] a, List<String> exp) {
        List<String> got = new ArrayList<>(new Solution().binaryTreePaths(Support.build(a)));
        List<String> e = new ArrayList<>(exp);
        Collections.sort(got); Collections.sort(e);
        if (!got.equals(e)) throw new AssertionError(Arrays.toString(a) + " expected " + e + " got " + got);
    }
    public static void main(String[] args) {
        check(new Integer[]{1, 2, 3, null, 5}, List.of("1->2->5", "1->3"));
        check(new Integer[]{1}, List.of("1"));
        check(new Integer[]{-100, -5, null, 7}, List.of("-100->-5->7"));
        check(new Integer[]{1, 1, 1}, List.of("1->1", "1->1"));
        check(new Integer[]{1, null, 2, null, 3}, List.of("1->2->3"));
        check(new Integer[]{0, -1, 2, 3, 4, 5, 6}, List.of("0->-1->3", "0->-1->4", "0->2->5", "0->2->6"));
        Random r = new Random(257);
        for (int t = 0; t < 200; t++) {
            int n = 1 + r.nextInt(30);
            Integer[] a = new Integer[n];
            for (int i = 0; i < n; i++) a[i] = (i > 0 && r.nextInt(4) == 0) ? null : r.nextInt(201) - 100;
            List<String> exp = new ArrayList<>();
            brute(Support.build(a), new ArrayList<>(), exp);
            check(a, exp);
        }
        System.out.println("all tests passed");
    }
}
