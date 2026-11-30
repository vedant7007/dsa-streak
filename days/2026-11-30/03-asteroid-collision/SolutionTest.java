import java.util.*;

public class SolutionTest {
    static int[] brute(int[] in) {
        List<Integer> a = new ArrayList<>();
        for (int x : in) a.add(x);
        boolean changed = true;
        while (changed) {
            changed = false;
            for (int i = 0; i + 1 < a.size(); i++) {
                int x = a.get(i), y = a.get(i + 1);
                if (x > 0 && y < 0) {
                    if (x > -y) a.remove(i + 1);
                    else if (x < -y) a.remove(i);
                    else { a.remove(i + 1); a.remove(i); }
                    changed = true;
                    break;
                }
            }
        }
        int[] r = new int[a.size()];
        for (int i = 0; i < r.length; i++) r[i] = a.get(i);
        return r;
    }

    static void check(int[] a, int[] exp) {
        int[] got = new Solution().asteroidCollision(a.clone());
        if (!Arrays.equals(got, exp)) throw new AssertionError("input " + Arrays.toString(a) + " expected " + Arrays.toString(exp) + " got " + Arrays.toString(got));
    }

    public static void main(String[] args) {
        check(new int[]{5, 10, -5}, new int[]{5, 10});
        check(new int[]{8, -8}, new int[]{});
        check(new int[]{10, 2, -5}, new int[]{10});
        check(new int[]{3, 5, -6, 2, -1, 4}, new int[]{-6, 2, 4});
        check(new int[]{-2, -1, 1, 2}, new int[]{-2, -1, 1, 2});
        check(new int[]{1, -2, -2, -2}, new int[]{-2, -2, -2});
        check(new int[]{5, 5, -5}, new int[]{5});
        check(new int[]{1000, -1000}, new int[]{});
        int[] big = new int[10000];
        for (int i = 0; i < big.length; i++) big[i] = i < 5000 ? 1 : -1000;
        check(big, brute(big));
        Random r = new Random(3);
        for (int t = 0; t < 200; t++) {
            int[] a = new int[2 + r.nextInt(10)];
            for (int i = 0; i < a.length; i++) { int v = 1 + r.nextInt(5); a[i] = r.nextBoolean() ? v : -v; }
            check(a, brute(a));
        }
        System.out.println("all tests passed");
    }
}
