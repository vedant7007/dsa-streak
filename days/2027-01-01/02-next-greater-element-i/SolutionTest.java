import java.util.*;

public class SolutionTest {
    static int[] brute(int[] a, int[] b) {
        int[] r = new int[a.length];
        for (int i = 0; i < a.length; i++) {
            r[i] = -1;
            int j = 0;
            while (b[j] != a[i]) j++;
            for (int k = j + 1; k < b.length; k++) if (b[k] > a[i]) { r[i] = b[k]; break; }
        }
        return r;
    }

    static void check(int[] a, int[] b, int[] exp) {
        int[] got = new Solution().nextGreaterElement(a, b);
        if (!Arrays.equals(got, exp))
            throw new AssertionError("nums1=" + Arrays.toString(a) + " nums2=" + Arrays.toString(b) + " expected " + Arrays.toString(exp) + " got " + Arrays.toString(got));
    }

    public static void main(String[] args) {
        check(new int[]{4, 1, 2}, new int[]{1, 3, 4, 2}, new int[]{-1, 3, -1});
        check(new int[]{2, 4}, new int[]{1, 2, 3, 4}, new int[]{3, -1});
        check(new int[]{0}, new int[]{0}, new int[]{-1});
        check(new int[]{5, 4, 3}, new int[]{5, 4, 3, 2, 1}, new int[]{-1, -1, -1});
        check(new int[]{1, 2, 3}, new int[]{1, 2, 3, 10000}, new int[]{2, 3, 10000});
        check(new int[]{3, 1}, new int[]{3, 1, 2, 4}, new int[]{4, 2});
        int[] big = new int[1000];
        for (int i = 0; i < 1000; i++) big[i] = 1000 - i;
        check(big, big, brute(big, big));
        Random rnd = new Random(496);
        for (int it = 0; it < 200; it++) {
            int m = 1 + rnd.nextInt(12);
            List<Integer> pool = new ArrayList<>();
            for (int v = 0; v <= 30; v++) pool.add(v);
            Collections.shuffle(pool, rnd);
            int[] b = new int[m];
            for (int i = 0; i < m; i++) b[i] = pool.get(i);
            List<Integer> sub = new ArrayList<>();
            for (int x : b) sub.add(x);
            Collections.shuffle(sub, rnd);
            int k = 1 + rnd.nextInt(m);
            int[] a = new int[k];
            for (int i = 0; i < k; i++) a[i] = sub.get(i);
            check(a, b, brute(a, b));
        }
        System.out.println("all tests ok");
    }
}
