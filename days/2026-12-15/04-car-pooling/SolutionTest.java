import java.util.*;

public class SolutionTest {
    static boolean brute(int[][] trips, int cap) {
        for (int x = 0; x <= 1000; x++) {
            int load = 0;
            for (int[] t : trips) if (t[1] <= x && x < t[2]) load += t[0];
            if (load > cap) return false;
        }
        return true;
    }
    static void check(int[][] trips, int cap, boolean exp) {
        boolean got = new Solution().carPooling(trips, cap);
        if (got != exp) throw new AssertionError("trips=" + Arrays.deepToString(trips) + " cap=" + cap + " expected " + exp + " got " + got);
    }
    public static void main(String[] args) {
        check(new int[][]{{2, 1, 5}, {3, 3, 7}}, 4, false);
        check(new int[][]{{2, 1, 5}, {3, 3, 7}}, 5, true);
        check(new int[][]{{3, 2, 7}, {3, 7, 9}, {8, 3, 9}}, 11, true);
        check(new int[][]{{1, 0, 1}}, 1, true);
        check(new int[][]{{2, 0, 1000}}, 1, false);
        check(new int[][]{{5, 0, 3}, {5, 3, 6}}, 5, true);
        check(new int[][]{{5, 0, 3}, {5, 2, 6}}, 9, false);
        int[][] many = new int[1000][];
        for (int i = 0; i < 1000; i++) many[i] = new int[]{100, 0, 1000};
        check(many, 100000, true);
        check(many, 99999, false);
        Random rnd = new Random(4);
        for (int k = 0; k < 200; k++) {
            int n = 1 + rnd.nextInt(6);
            int[][] trips = new int[n][];
            for (int i = 0; i < n; i++) {
                int a = rnd.nextInt(15), b = a + 1 + rnd.nextInt(10);
                trips[i] = new int[]{1 + rnd.nextInt(5), a, b};
            }
            int cap = 1 + rnd.nextInt(15);
            check(trips, cap, brute(trips, cap));
        }
        System.out.println("all tests ok");
    }
}
