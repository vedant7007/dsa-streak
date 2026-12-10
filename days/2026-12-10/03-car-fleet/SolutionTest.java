import java.util.*;

public class SolutionTest {
    static int brute(int target, int[] pos, int[] sp) {
        int n = pos.length;
        Integer[] idx = new Integer[n];
        for (int i = 0; i < n; i++) idx[i] = i;
        Arrays.sort(idx, (a, b) -> pos[b] - pos[a]);
        List<long[]> fleets = new ArrayList<>();
        for (int i : idx) {
            long num = target - pos[i], den = sp[i];
            if (fleets.isEmpty()) { fleets.add(new long[]{num, den}); continue; }
            long[] last = fleets.get(fleets.size() - 1);
            if (num * last[1] > last[0] * den) fleets.add(new long[]{num, den});
        }
        return fleets.size();
    }

    static void check(int target, int[] p, int[] s, int exp) {
        int got = new Solution().carFleet(target, p, s);
        if (got != exp) throw new AssertionError("target=" + target + " " + Arrays.toString(p) + " " + Arrays.toString(s) + " expected " + exp + " got " + got);
    }

    public static void main(String[] args) {
        check(12, new int[]{10, 8, 0, 5, 3}, new int[]{2, 4, 1, 1, 3}, 3);
        check(10, new int[]{3}, new int[]{3}, 1);
        check(100, new int[]{0, 2, 4}, new int[]{4, 2, 1}, 1);
        check(10, new int[]{0, 4, 2}, new int[]{2, 1, 3}, 1);
        check(10, new int[]{6, 8}, new int[]{3, 2}, 2);
        check(10, new int[]{0, 5}, new int[]{2, 1}, 1);
        check(1000000, new int[]{0, 999999}, new int[]{1000000, 1}, 1);
        check(10, new int[]{1, 2, 3}, new int[]{1, 1, 1}, 3);
        Random rnd = new Random(5);
        for (int t = 0; t < 200; t++) {
            int target = 1 + rnd.nextInt(30);
            int n = 1 + rnd.nextInt(Math.min(target, 8));
            TreeSet<Integer> s = new TreeSet<>();
            while (s.size() < n) s.add(rnd.nextInt(target));
            int[] p = new int[n], sp = new int[n];
            int k = 0;
            for (int x : s) { p[k] = x; sp[k] = 1 + rnd.nextInt(6); k++; }
            check(target, p, sp, brute(target, p, sp));
        }
        System.out.println("all tests passed");
    }
}
