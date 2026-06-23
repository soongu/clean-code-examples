package cleancode.functions.onething;

public class OrderTotalBefore {

    public int total(Order order) {
        int subtotal = 0;
        for (int price : order.itemPrices()) {
            subtotal += price;
        }
        int tax = (int) (subtotal * 0.1);
        int shipping = subtotal >= 50000 ? 0 : 3000;
        return subtotal + tax + shipping;
    }
}
