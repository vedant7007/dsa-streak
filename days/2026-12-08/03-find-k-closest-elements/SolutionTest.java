import java.util.*;

public class SolutionTest {
    static List<Integer> brute(int[] arr, int k, int x) {
        List<Integer> all = new ArrayList<>();
        for (int v : arr) all.add(v);
        all.sort((a, b) -> {
            int da = Math.abs(a - x), db = Math.abs(b - x);
            return da != db ? da - db : a - b;
        });
        List<Integer> res = new ArrayList<>(all.subList(0, k));
        Collections.sort(res);
        return res;
    }

    static void check(int[] arr, int k, int x, List<Integer> exp) {
        List<Integer> got = new Solution().findClosestElements(arr, k, x);
        if (!got.equals(exp)) throw new AssertionError(Arrays.toString(arr) + " k=" + k + " x=" + x + " expected " + exp + " got " + got);
    }

    public static void main(String[] args) {
        check(new int[]{1, 2, 3, 4, 5}, 4, 3, List.of(1, 2, 3, 4));
        check(new int[]{1, 1, 2, 3, 4, 5}, 4, -1, List.of(1, 1, 2, 3));
        check(new int[]{7}, 1, 100, List.of(7));
        check(new int[]{1, 2, 3, 4, 5}, 5, 3, List.of(1, 2, 3, 4, 5));
        check(new int[]{1, 2, 3, 4, 5}, 2, 100, List.of(4, 5));
        check(new int[]{1, 3}, 1, 2, List.of(1));
        check(new int[]{-5, -3, 0, 0, 0, 2}, 3, -1, List.of(0, 0, 0));
        Random rnd = new Random(3);
        for (int t = 0; t < 200; t++) {
            int n = 1 + rnd.nextInt(10);
            int[] a = new int[n];
            for (int i = 0; i < n; i++) a[i] = rnd.nextInt(21) - 10;
            Arrays.sort(a);
            int k = 1 + rnd.nextInt(n);
            int x = rnd.nextInt(31) - 15;
            check(a, k, x, brute(a, k, x));
        }
        System.out.println("All tests passed");
    }
}
