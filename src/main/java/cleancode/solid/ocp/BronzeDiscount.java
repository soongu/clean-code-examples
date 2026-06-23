package cleancode.solid.ocp;

/** BRONZE 등급 — 5% 할인. */
public class BronzeDiscount implements DiscountPolicy {

    @Override
    public int discountedPrice(int price) {
        return price - price * 5 / 100;
    }
}
