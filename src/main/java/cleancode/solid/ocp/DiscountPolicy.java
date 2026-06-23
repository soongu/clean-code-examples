package cleancode.solid.ocp;

/**
 * 할인 정책의 확장점(extension point).
 *
 * "등급마다 가격을 어떻게 깎느냐"를 이 약속 하나로 추상화했다.
 * 새 등급은 이 인터페이스를 구현한 새 클래스를 "추가"하면 끝 — 기존 코드는 건드리지 않는다.
 */
public interface DiscountPolicy {

    int discountedPrice(int price);
}
