import java.util.*;

public class SolutionTest {
    static boolean brute(List<Integer> cards, int k) {
        if (cards.isEmpty()) return true;
        if (cards.size() % k != 0) return false;
        int n = cards.size();
        int first = cards.get(0);
        List<Integer> rest = new ArrayList<>(cards.subList(1, n));
        return pick(rest, first + 1, k - 1, k);
    }
    static boolean pick(List<Integer> cards, int need, int left, int k) {
        if (left == 0) return brute(cards, k);
        Set<Integer> tried = new HashSet<>();
        for (int i = 0; i < cards.size(); i++) {
            if (cards.get(i) == need && tried.add(i)) {
                List<Integer> rest = new ArrayList<>(cards);
                rest.remove(i);
                return pick(rest, need + 1, left - 1, k);
            }
        }
        return false;
    }
    static boolean bruteAll(int[] hand, int k) {
        List<Integer> l = new ArrayList<>();
        for (int x : hand) l.add(x);
        if (l.size() % k != 0) return false;
        return tryAll(l, k);
    }
    static boolean tryAll(List<Integer> l, int k) {
        if (l.isEmpty()) return true;
        Set<Integer> starts = new HashSet<>(l);
        for (int s : starts) {
            List<Integer> rest = new ArrayList<>(l);
            boolean ok = true;
            for (int x = s; x < s + k; x++) {
                if (!rest.remove(Integer.valueOf(x))) { ok = false; break; }
            }
            if (ok && tryAll(rest, k)) return true;
        }
        return false;
    }
    static void check(int[] hand, int k, boolean exp) {
        boolean got = new Solution().isNStraightHand(hand.clone(), k);
        if (got != exp) throw new AssertionError(Arrays.toString(hand) + " k=" + k + " expected " + exp + " got " + got);
    }
    public static void main(String[] args) {
        check(new int[]{1, 2, 3, 6, 2, 3, 4, 7, 8}, 3, true);
        check(new int[]{1, 2, 3, 4, 5}, 4, false);
        check(new int[]{7}, 1, true);
        check(new int[]{5, 5, 5}, 1, true);
        check(new int[]{1, 1, 2, 2, 3, 3}, 3, true);
        check(new int[]{1, 2, 4, 5}, 2, true);
        check(new int[]{1, 3}, 2, false);
        check(new int[]{0, 1000000000}, 2, false);
        Random r = new Random(5);
        for (int t = 0; t < 300; t++) {
            int[] a = new int[1 + r.nextInt(8)];
            for (int i = 0; i < a.length; i++) a[i] = r.nextInt(5);
            int k = 1 + r.nextInt(3);
            check(a, k, bruteAll(a, k));
        }
        System.out.println("all tests passed");
    }
}
