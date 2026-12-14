import java.util.*;

public class SolutionTest {
    static void check(int[] a, int[] exp) {
        ListNode head = Support.build(a);
        List<Integer> got = Support.toList(new Solution().middleNode(head));
        List<Integer> want = new ArrayList<>();
        for (int x : exp) want.add(x);
        if (!got.equals(want)) throw new AssertionError("list=" + Arrays.toString(a) + " expected " + want + " got " + got);
    }
    public static void main(String[] args) {
        check(new int[]{1, 2, 3, 4, 5}, new int[]{3, 4, 5});
        check(new int[]{1, 2, 3, 4, 5, 6}, new int[]{4, 5, 6});
        check(new int[]{7}, new int[]{7});
        check(new int[]{1, 2}, new int[]{2});
        check(new int[]{5, 5, 5}, new int[]{5, 5});
        Random rnd = new Random(3);
        for (int t = 0; t < 200; t++) {
            int n = 1 + rnd.nextInt(100);
            int[] a = new int[n];
            for (int i = 0; i < n; i++) a[i] = 1 + rnd.nextInt(100);
            ListNode head = Support.build(a);
            ListNode exp = head;
            for (int i = 0; i < n / 2; i++) exp = exp.next;
            ListNode got = new Solution().middleNode(head);
            if (got != exp) throw new AssertionError("random n=" + n + " wrong node, expected index " + (n / 2));
        }
        System.out.println("all tests ok");
    }
}
