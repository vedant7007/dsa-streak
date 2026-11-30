import java.util.*;

public class SolutionTest {
    static void eq(double got, double exp, String msg) {
        if (Math.abs(got - exp) > 1e-5) throw new AssertionError(msg + " expected " + exp + " got " + got);
    }

    public static void main(String[] args) {
        Cashier c = new Cashier(3, 50, new int[]{1, 2, 3, 4, 5, 6, 7}, new int[]{100, 200, 300, 400, 300, 200, 100});
        eq(c.getBill(new int[]{1, 2}, new int[]{1, 2}), 500.0, "ex1 call1");
        eq(c.getBill(new int[]{3, 7}, new int[]{10, 10}), 4000.0, "ex1 call2");
        eq(c.getBill(new int[]{1, 2, 3, 4, 5, 6, 7}, new int[]{1, 1, 1, 1, 1, 1, 1}), 800.0, "ex1 call3");
        eq(c.getBill(new int[]{4}, new int[]{10}), 4000.0, "ex1 call4");
        eq(c.getBill(new int[]{7, 3}, new int[]{10, 10}), 4000.0, "ex1 call5");
        eq(c.getBill(new int[]{7, 5, 3, 1, 6, 4, 2}, new int[]{10, 10, 10, 9, 9, 9, 7}), 7350.0, "ex1 call6");
        eq(c.getBill(new int[]{2, 3, 5}, new int[]{5, 3, 2}), 2500.0, "ex1 call7");

        Cashier one = new Cashier(1, 100, new int[]{5}, new int[]{7});
        eq(one.getBill(new int[]{5}, new int[]{3}), 0.0, "n=1 discount 100");
        Cashier zero = new Cashier(1, 0, new int[]{5}, new int[]{7});
        eq(zero.getBill(new int[]{5}, new int[]{3}), 21.0, "discount 0");
        Cashier odd = new Cashier(2, 33, new int[]{200}, new int[]{1});
        eq(odd.getBill(new int[]{200}, new int[]{1}), 1.0, "odd first");
        eq(odd.getBill(new int[]{200}, new int[]{1}), 0.67, "odd discount fraction");
        int[] ids = new int[200], pr = new int[200], am = new int[200];
        for (int i = 0; i < 200; i++) { ids[i] = i + 1; pr[i] = 1000; am[i] = 1000; }
        Cashier big = new Cashier(1, 1, ids, pr);
        eq(big.getBill(ids, am), 200000000.0 * 0.99, "max size");

        Random r = new Random(11);
        for (int t = 0; t < 200; t++) {
            int k = 1 + r.nextInt(8), n = 1 + r.nextInt(4), d = r.nextInt(101);
            int[] p = new int[k], pc = new int[k];
            List<Integer> pool = new ArrayList<>();
            for (int i = 1; i <= 200; i++) pool.add(i);
            Collections.shuffle(pool, r);
            Map<Integer, Integer> m = new HashMap<>();
            for (int i = 0; i < k; i++) { p[i] = pool.get(i); pc[i] = 1 + r.nextInt(1000); m.put(p[i], pc[i]); }
            Cashier cs = new Cashier(n, d, p, pc);
            for (int call = 1; call <= 10; call++) {
                int len = 1 + r.nextInt(k);
                int[] pd = Arrays.copyOf(p, len), a = new int[len];
                long sub = 0;
                for (int i = 0; i < len; i++) { a[i] = 1 + r.nextInt(1000); sub += (long) m.get(pd[i]) * a[i]; }
                double exp = call % n == 0 ? sub * ((100 - d) / 100.0) : sub;
                eq(cs.getBill(pd, a), exp, "random t=" + t + " call=" + call);
            }
        }
        System.out.println("all tests passed");
    }
}
