import java.util.*;

public class SolutionTest {
    static void check(int iv, int[] a, int[] b, int sa, int sb) {
        ListNode[] r = Support.build(iv, a, b, sa, sb);
        ListNode got = new Solution().getIntersectionNode(r[0], r[1]);
        if (got != r[2]) throw new AssertionError("A=" + Arrays.toString(a) + " B=" + Arrays.toString(b) + " expected " + (r[2] == null ? "null" : r[2].val) + " got " + (got == null ? "null" : got.val));
        if (iv != 0 && got.val != iv) throw new AssertionError("wrong value " + got.val);
    }

    public static void main(String[] args) {
        check(8, new int[]{4, 1, 8, 4, 5}, new int[]{5, 6, 1, 8, 4, 5}, 2, 3);
        check(2, new int[]{1, 9, 1, 2, 4}, new int[]{3, 2, 4}, 3, 1);
        check(0, new int[]{2, 6, 4}, new int[]{1, 5}, 3, 2);
        check(1, new int[]{1}, new int[]{1}, 0, 0);
        check(0, new int[]{1}, new int[]{1}, 1, 1);
        check(3, new int[]{1, 2, 3}, new int[]{3}, 2, 0);
        check(5, new int[]{5, 6, 7}, new int[]{9, 9, 9, 9, 5, 6, 7}, 0, 4);
        Random rnd = new Random(2);
        for (int t = 0; t < 200; t++) {
            int la = 1 + rnd.nextInt(8), lb = 1 + rnd.nextInt(8);
            boolean inter = rnd.nextBoolean();
            int tail = inter ? 1 + rnd.nextInt(Math.min(la, lb)) : 0;
            int[] a = new int[la], b = new int[lb];
            for (int i = 0; i < la; i++) a[i] = 1 + rnd.nextInt(5);
            for (int i = 0; i < lb; i++) b[i] = 1 + rnd.nextInt(5);
            for (int i = 0; i < tail; i++) b[lb - tail + i] = a[la - tail + i];
            if (inter) check(a[la - tail], a, b, la - tail, lb - tail);
            else check(0, a, b, la, lb);
        }
        System.out.println("all tests passed");
    }
}
