import java.util.*;

public class SolutionTest {
    static void check(int[] a, int[] exp) {
        int[] arr = a.clone();
        new Solution().nextPermutation(arr);
        if (!Arrays.equals(arr, exp)) throw new AssertionError(Arrays.toString(a) + " expected " + Arrays.toString(exp) + " got " + Arrays.toString(arr));
    }
    static List<int[]> all = new ArrayList<>();
    static void gen(int[] a, int idx) {
        if (idx == a.length) { all.add(a.clone()); return; }
        for (int i = idx; i < a.length; i++) {
            int t = a[idx]; a[idx] = a[i]; a[i] = t;
            gen(a, idx + 1);
            t = a[idx]; a[idx] = a[i]; a[i] = t;
        }
    }
    static int[] brute(int[] a) {
        all.clear();
        gen(a.clone(), 0);
        all.sort(Arrays::compare);
        List<int[]> uniq = new ArrayList<>();
        for (int[] p : all) if (uniq.isEmpty() || !Arrays.equals(uniq.get(uniq.size() - 1), p)) uniq.add(p);
        for (int i = 0; i < uniq.size(); i++) if (Arrays.equals(uniq.get(i), a)) return uniq.get((i + 1) % uniq.size()).clone();
        throw new RuntimeException();
    }
    public static void main(String[] args) {
        check(new int[]{1, 2, 3}, new int[]{1, 3, 2});
        check(new int[]{3, 2, 1}, new int[]{1, 2, 3});
        check(new int[]{1, 1, 5}, new int[]{1, 5, 1});
        check(new int[]{1}, new int[]{1});
        check(new int[]{2, 2, 2}, new int[]{2, 2, 2});
        check(new int[]{1, 3, 2}, new int[]{2, 1, 3});
        check(new int[]{1, 5, 1}, new int[]{5, 1, 1});
        check(new int[]{0, 100}, new int[]{100, 0});
        Random r = new Random(31);
        for (int t = 0; t < 200; t++) {
            int n = 1 + r.nextInt(6);
            int[] a = new int[n];
            for (int i = 0; i < n; i++) a[i] = r.nextInt(4);
            check(a, brute(a));
        }
        System.out.println("all tests passed");
    }
}
