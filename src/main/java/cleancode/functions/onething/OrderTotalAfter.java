package cleancode.functions.onething;

public class OrderTotalAfter {

    private static final double TAX_RATE = 0.1;
    private static final int FREE_SHIPPING_THRESHOLD = 50000;
    private static final int SHIPPING_FEE = 3000;

    public int total(Order order) {
        int subtotal = subtotal(order);
        return subtotal + tax(subtotal) + shippingFee(subtotal);
    }

    private int subtotal(Order order) {
        int subtotal = 0;
        for (int price : order.itemPrices()) {
            subtotal += price;
        }
        return subtotal;
    }

    private int tax(int subtotal) {
        return (int) (subtotal * TAX_RATE);
    }

    private int shippingFee(int subtotal) {
        return subtotal >= FREE_SHIPPING_THRESHOLD ? 0 : SHIPPING_FEE;
    }
}
