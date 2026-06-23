package cleancode.errors.nullreturn;

/**
 * 할인 정책. 원가를 받아 할인된 가격을 돌려준다.
 *
 * "할인이 없음" 도 정책의 한 종류로 본다(NoDiscountPolicy).
 * 그래서 호출부는 null 을 만날 일이 없다.
 */
public interface DiscountPolicy {

    int applyTo(int price);
}
