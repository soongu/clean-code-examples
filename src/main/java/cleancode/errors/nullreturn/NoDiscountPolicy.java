package cleancode.errors.nullreturn;

/**
 * 특수 케이스 객체(Null Object) — 아무것도 깎지 않는 할인 정책.
 *
 * "할인 없음" 을 null 대신 이 객체로 표현한다.
 * 호출부는 정책이 무엇이든 applyTo 를 그냥 호출하면 되고, null 검사가 필요 없다.
 */
public class NoDiscountPolicy implements DiscountPolicy {

    public static final NoDiscountPolicy NONE = new NoDiscountPolicy();

    @Override
    public int applyTo(int price) {
        return price;  // 원가 그대로 — 깎지 않는다
    }
}
