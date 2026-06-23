package cleancode.functions.dry;

public class DiscountAfter {

    private static final double LOYAL_RATE = 0.2;
    private static final double REPEAT_RATE = 0.1;
    private static final double EVENT_RATE = 0.3;

    public int loyalPrice(int price) {
        return applyDiscount(price, LOYAL_RATE);
    }

    public int repeatPrice(int price) {
        return applyDiscount(price, REPEAT_RATE);
    }

    public int eventPrice(int price) {
        return applyDiscount(price, EVENT_RATE);
    }

    private int applyDiscount(int price, double rate) {
        return price - (int) (price * rate);
    }
}
