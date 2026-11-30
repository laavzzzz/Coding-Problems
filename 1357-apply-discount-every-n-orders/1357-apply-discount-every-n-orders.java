import java.util.*;

class Cashier {
    private int n;
    private double discount;
    private int customerCount;
    private Map<Integer, Integer> priceMap;

    public Cashier(int n, int discount, int[] products, int[] prices) {
        this.n = n;
        this.discount = discount;
        this.customerCount = 0;
        this.priceMap = new HashMap<>();
        for (int i = 0; i < products.length; i++) {
            priceMap.put(products[i], prices[i]);
        }
    }

    public double getBill(int[] product, int[] amount) {
        customerCount++;

        double subtotal = 0;
        for (int i = 0; i < product.length; i++) {
            subtotal += (double) amount[i] * priceMap.get(product[i]);
        }

        if (customerCount % n == 0) {
            subtotal = subtotal * ((100 - discount) / 100.0);
        }

        return subtotal;
    }
}