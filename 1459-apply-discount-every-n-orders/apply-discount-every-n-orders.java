import java.util.HashMap;
import java.util.Map;

class Cashier {
    private int n;
    private int discount;
    private Map<Integer, Integer> mp; // prod_id -> price
    private int customerNumber = 0;

    public Cashier(int n, int discount, int[] products, int[] prices) {
        this.n = n;
        this.discount = discount;
        this.mp = new HashMap<>();

        for (int i = 0; i < products.length; i++) {
            int id = products[i];
            int price = prices[i];
            mp.put(id, price);
        }
    }

    public double getBill(int[] product, int[] amount) {
        customerNumber++;
        double bill = 0;

        for (int i = 0; i < product.length; i++) {
            int id = product[i];
            int count = amount[i];
            bill += mp.get(id) * count;
        }

        if (customerNumber == n) {
            customerNumber = 0;
            bill = bill * ((100 - discount) / 100.0);
        }

        return bill;
    }
}

/**
 * Your Cashier object will be instantiated and called as such:
 * Cashier obj = new Cashier(n, discount, products, prices);
 * double param_1 = obj.getBill(product,amount);
 */