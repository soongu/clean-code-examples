package cleancode.naming.magicnumber;

public class DiscountAfter {

    private static final int LOYAL_CUSTOMER_THRESHOLD = 10;
    private static final int REPEAT_CUSTOMER_THRESHOLD = 3;
    private static final double LOYAL_DISCOUNT_RATE = 0.2;
    private static final double REPEAT_DISCOUNT_RATE = 0.1;

    public int finalPrice(int price, int purchaseCount) {
        if (purchaseCount >= LOYAL_CUSTOMER_THRESHOLD) {
            return price - (int) (price * LOYAL_DISCOUNT_RATE);
        } else if (purchaseCount >= REPEAT_CUSTOMER_THRESHOLD) {
            return price - (int) (price * REPEAT_DISCOUNT_RATE);
        }
        return price;
    }
}
