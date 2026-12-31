import java.util.*;

public class SolutionTest {
    static List<Integer> brute(int[] a) {
        List<Integer> r = new ArrayList<>();
        for (int i = 0; i < a.length; i += 2) {
            if (i + 1 < a.length) { r.add(a[i + 1]); r.add(a[i]); }
            else r.add(a[i]);
        }
        return r;
    }

    static void check(int[] a, List<Integer> exp) {
        ListNode h = Support.build(a);
        Set<ListNode> orig = Collections.newSetFromMap(new IdentityHashMap<>());
        for (ListNode t = h; t != null; t = t.next) orig.add(t);
        ListNode res = new Solution().swapPairs(h);
        List<Integer> got = Support.toList(res);
        if (!got.equals(exp)) throw new AssertionError("input=" + Arrays.toString(a) + " expected " + exp + " got " + got);
        for (ListNode t = res; t != null; t = t.next)
            if (!orig.contains(t)) throw new AssertionError("new node created for input " + Arrays.toString(a));
    }

    public static void main(String[] args) {
        check(new int[]{1, 2, 3, 4}, List.of(2, 1, 4, 3));
        check(new int[]{}, List.of());
        check(new int[]{1}, List.of(1));
        check(new int[]{1, 2, 3}, List.of(2, 1, 3));
        check(new int[]{5, 5}, List.of(5, 5));
        check(new int[]{0, 100, 0, 100, 7}, List.of(100, 0, 100, 0, 7));
        int[] big = new int[100];
        for (int i = 0; i < 100; i++) big[i] = i;
        check(big, brute(big));
        Random rnd = new Random(24);
        for (int it = 0; it < 200; it++) {
            int[] a = new int[rnd.nextInt(12)];
            for (int i = 0; i < a.length; i++) a[i] = rnd.nextInt(101);
            check(a, brute(a));
        }
        System.out.println("all tests ok");
    }
}
