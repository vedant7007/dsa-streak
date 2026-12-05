import java.util.*;

public class SolutionTest {
    static int brute(int[] a) {
        List<Integer> l = new ArrayList<>();
        for (int x : a) l.add(x);
        while (l.size() > 1) {
            Collections.sort(l);
            int y = l.remove(l.size() - 1), x = l.remove(l.size() - 1);
            if (y != x) l.add(y - x);
        }
        return l.isEmpty() ? 0 : l.get(0);
    }

    static void check(int[] a, int exp) {
        int got = new Solution().lastStoneWeight(a.clone());
        if (got != exp) throw new AssertionError(Arrays.toString(a) + " expected " + exp + " got " + got);
    }

    public static void main(String[] args) {
        check(new int[]{2, 7, 4, 1, 8, 1}, 1);
        check(new int[]{1}, 1);
        check(new int[]{5, 5}, 0);
        check(new int[]{3, 3, 3}, 3);
        check(new int[]{1000, 1}, 999);
        check(new int[]{10, 4, 2, 10}, 2);
        Random rnd = new Random(11);
        for (int t = 0; t < 200; t++) {
            int n = 1 + rnd.nextInt(30);
            int[] a = new int[n];
            for (int i = 0; i < n; i++) a[i] = 1 + rnd.nextInt(rnd.nextBoolean() ? 5 : 1000);
            check(a, brute(a));
        }
        System.out.println("All tests passed");
    }
}
