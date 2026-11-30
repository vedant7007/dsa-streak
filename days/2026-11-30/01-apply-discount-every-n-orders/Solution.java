class Cashier {
    int n, d, cnt;
    int[] p = new int[201];

    public Cashier(int n, int discount, int[] products, int[] prices) {
        this.n = n;
        this.d = discount;
        for (int i = 0; i < products.length; i++) p[products[i]] = prices[i];
    }

    public double getBill(int[] product, int[] amount) {
        cnt++;
        double sum = 0;
        for (int i = 0; i < product.length; i++) sum += p[product[i]] * amount[i];
        if (cnt % n == 0) sum = sum * (100 - d) / 100;
        return sum;
    }
}
