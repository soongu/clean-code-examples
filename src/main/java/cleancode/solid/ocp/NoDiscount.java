package cleancode.solid.ocp;

/** 등급 없음 — 할인하지 않는다(정가 그대로). */
public class NoDiscount implements DiscountPolicy {

    @Override
    public int discountedPrice(int price) {
        return price;
    }
}
