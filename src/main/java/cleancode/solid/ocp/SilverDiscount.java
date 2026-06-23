package cleancode.solid.ocp;

/** SILVER 등급 — 10% 할인. */
public class SilverDiscount implements DiscountPolicy {

    @Override
    public int discountedPrice(int price) {
        return price - price * 10 / 100;
    }
}
