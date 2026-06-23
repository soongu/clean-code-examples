package cleancode.errors.nullreturn;

/**
 * 기본 할인 정책 — 10% 를 깎아 준다.
 */
public class BasicDiscountPolicy implements DiscountPolicy {

    private static final double DISCOUNT_RATE = 0.1;

    @Override
    public int applyTo(int price) {
        return (int) (price * (1 - DISCOUNT_RATE));
    }
}
