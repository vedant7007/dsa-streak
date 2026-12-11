import java.util.*;

public class SolutionTest {
    static List<String> norm(List<List<Integer>> ll) {
        List<String> out = new ArrayList<>();
        for (List<Integer> l : ll) {
            List<Integer> c = new ArrayList<>(l);
            Collections.sort(c);
            out.add(c.toString());
        }
        Collections.sort(out);
        return out;
    }
    static List<List<Integer>> brute(int[] nums) {
        int n = nums.length;
        Set<List<Integer>> set = new HashSet<>();
        for (int mask = 0; mask < (1 << n); mask++) {
            List<Integer> l = new ArrayList<>();
            for (int i = 0; i < n; i++) if ((mask >> i & 1) == 1) l.add(nums[i]);
            Collections.sort(l);
            set.add(l);
        }
        return new ArrayList<>(set);
    }
    static void check(int[] nums, List<List<Integer>> exp) {
        List<List<Integer>> got = new Solution().subsetsWithDup(nums.clone());
        List<String> g = norm(got), e = norm(exp);
        if (!g.equals(e)) throw new AssertionError(Arrays.toString(nums) + " expected " + e + " got " + g);
        if (new HashSet<>(g).size() != g.size()) throw new AssertionError("duplicates in output for " + Arrays.toString(nums));
    }
    public static void main(String[] args) {
        check(new int[]{1, 2, 2}, Arrays.asList(Arrays.asList(), Arrays.asList(1), Arrays.asList(1, 2), Arrays.asList(1, 2, 2), Arrays.asList(2), Arrays.asList(2, 2)));
        check(new int[]{0}, Arrays.asList(Arrays.asList(), Arrays.asList(0)));
        check(new int[]{3, 3, 3}, Arrays.asList(Arrays.asList(), Arrays.asList(3), Arrays.asList(3, 3), Arrays.asList(3, 3, 3)));
        check(new int[]{-10, 10}, brute(new int[]{-10, 10}));
        check(new int[]{4, 4, 4, 1, 4}, brute(new int[]{4, 4, 4, 1, 4}));
        int[] all = new int[10];
        for (int i = 0; i < 10; i++) all[i] = i - 5;
        check(all, brute(all));
        Random r = new Random(11);
        for (int k = 0; k < 200; k++) {
            int[] a = new int[1 + r.nextInt(8)];
            for (int i = 0; i < a.length; i++) a[i] = r.nextInt(5) - 2;
            check(a, brute(a));
        }
        System.out.println("all tests passed");
    }
}
