import java.util.*;

public class SolutionTest {
    static void check(int[] a, int exp) {
        int got = new Solution().findDuplicate(a.clone());
        if (got != exp) throw new AssertionError(Arrays.toString(a) + " expected " + exp + " got " + got);
    }

    public static void main(String[] args) {
        check(new int[]{1, 3, 4, 2, 2}, 2);
        check(new int[]{3, 1, 3, 4, 2}, 3);
        check(new int[]{3, 3, 3, 3, 3}, 3);
        check(new int[]{1, 1}, 1);
        check(new int[]{2, 2, 2}, 2);
        check(new int[]{1, 4, 4, 2, 4}, 4);
        int n = 100000;
        int[] big = new int[n + 1];
        for (int i = 0; i < n; i++) big[i] = i + 1;
        big[n] = 77777;
        check(big, 77777);
        Random rnd = new Random(4);
        for (int t = 0; t < 200; t++) {
            int m = 1 + rnd.nextInt(10);
            int d = 1 + rnd.nextInt(m);
            List<Integer> list = new ArrayList<>();
            for (int i = 1; i <= m; i++) list.add(i);
            int extra = 1 + rnd.nextInt(m);
            for (int i = 0; i < m && extra > 0; i++) {
                if (list.get(i) != d && rnd.nextBoolean()) { list.set(i, d); extra--; }
            }
            list.add(d);
            Collections.shuffle(list, rnd);
            int[] a = new int[list.size()];
            for (int i = 0; i < a.length; i++) a[i] = list.get(i);
            check(a, d);
        }
        System.out.println("all tests passed");
    }
}
