import java.util.*;

public class SolutionTest {
    static int brute(int n, int presses) {
        Set<String> cur = new HashSet<>();
        boolean[] init = new boolean[n + 1];
        Arrays.fill(init, true);
        cur.add(Arrays.toString(init));
        Set<String> seen = new HashSet<>();
        Map<String, boolean[]> st = new HashMap<>();
        st.put(Arrays.toString(init), init);
        for (int p = 0; p < presses; p++) {
            Map<String, boolean[]> nxt = new HashMap<>();
            for (boolean[] b : st.values()) {
                for (int btn = 1; btn <= 4; btn++) {
                    boolean[] c = b.clone();
                    for (int j = 1; j <= n; j++) {
                        if (btn == 1 || (btn == 2 && j % 2 == 0) || (btn == 3 && j % 2 == 1) || (btn == 4 && j % 3 == 1)) c[j] = !c[j];
                    }
                    nxt.put(Arrays.toString(c), c);
                }
            }
            st = nxt;
            if (p > 6) break;
        }
        if (presses > 7) {
            int extra = presses - 8;
            if (extra % 2 == 1) {
                Map<String, boolean[]> nxt = new HashMap<>();
                for (boolean[] b : st.values()) for (int btn = 1; btn <= 4; btn++) {
                    boolean[] c = b.clone();
                    for (int j = 1; j <= n; j++) if (btn == 1 || (btn == 2 && j % 2 == 0) || (btn == 3 && j % 2 == 1) || (btn == 4 && j % 3 == 1)) c[j] = !c[j];
                    nxt.put(Arrays.toString(c), c);
                }
                st = nxt;
            }
        }
        return st.size();
    }
    static void check(int n, int p, int exp) {
        int got = new Solution().flipLights(n, p);
        if (got != exp) throw new AssertionError("n=" + n + " presses=" + p + " expected " + exp + " got " + got);
    }
    public static void main(String[] args) {
        check(1, 1, 2);
        check(2, 1, 3);
        check(3, 1, 4);
        check(1, 0, 1);
        check(1000, 0, 1);
        check(1, 1000, 2);
        check(2, 2, 4);
        check(3, 2, 7);
        check(3, 3, 8);
        check(1000, 1000, 8);
        for (int n = 1; n <= 12; n++) for (int p = 0; p <= 10; p++) check(n, p, brute(n, p));
        Random r = new Random(672);
        for (int t = 0; t < 200; t++) { int n = 1 + r.nextInt(20), p = r.nextInt(12); check(n, p, brute(n, p)); }
        System.out.println("all tests passed");
    }
}
