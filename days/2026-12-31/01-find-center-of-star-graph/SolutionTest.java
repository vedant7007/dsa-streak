import java.util.*;

public class SolutionTest {
    static void check(int[][] e, int exp) {
        int got = new Solution().findCenter(e);
        if (got != exp) throw new AssertionError("edges=" + Arrays.deepToString(e) + " expected " + exp + " got " + got);
    }

    public static void main(String[] args) {
        check(new int[][]{{1, 2}, {2, 3}, {4, 2}}, 2);
        check(new int[][]{{1, 2}, {5, 1}, {1, 3}, {1, 4}}, 1);
        check(new int[][]{{1, 3}, {2, 3}}, 3);
        check(new int[][]{{2, 1}, {1, 3}}, 1);
        check(new int[][]{{3, 1}, {3, 2}}, 3);
        Random rnd = new Random(31);
        for (int it = 0; it < 200; it++) {
            int n = 3 + rnd.nextInt(20);
            int c = 1 + rnd.nextInt(n);
            List<int[]> list = new ArrayList<>();
            for (int v = 1; v <= n; v++) {
                if (v == c) continue;
                list.add(rnd.nextBoolean() ? new int[]{c, v} : new int[]{v, c});
            }
            Collections.shuffle(list, rnd);
            check(list.toArray(new int[0][]), c);
        }
        int n = 100000;
        int[][] big = new int[n - 1][];
        for (int i = 0, v = 1; v <= n; v++) if (v != 77777) big[i++] = new int[]{v, 77777};
        check(big, 77777);
        System.out.println("all tests ok");
    }
}
