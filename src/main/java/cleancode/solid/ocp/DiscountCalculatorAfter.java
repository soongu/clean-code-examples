package cleancode.solid.ocp;

/**
 * After — 확장에 열리고 수정에 닫힌다(OCP 준수).
 *
 * 이 클래스는 "어떤 등급"인지 모른다. DiscountPolicy 라는 약속에만 기댄다.
 * 새 등급(PLATINUM)이 생겨도 PlatinumDiscount 클래스를 하나 추가할 뿐,
 * 이 메서드는 영원히 한 줄도 바뀌지 않는다.
 */
public class DiscountCalculatorAfter {

    public int discountedPrice(DiscountPolicy policy, int price) {
        return policy.discountedPrice(price);
    }
}
