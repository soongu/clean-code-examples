package cleancode.solid.ocp;

/** GOLD 등급 — 20% 할인. */
public class GoldDiscount implements DiscountPolicy {

    @Override
    public int discountedPrice(int price) {
        return price - price * 20 / 100;
    }
}
