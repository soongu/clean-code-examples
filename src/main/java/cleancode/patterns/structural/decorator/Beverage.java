package cleancode.patterns.structural.decorator;

/**
 * 음료의 약속(컴포넌트). 값과 설명, 두 가지만 안다.
 *
 * 기본 음료든, 우유를 더한 음료든, 시럽까지 더한 음료든 모두 이 인터페이스 하나로 본다.
 * 그래서 "감싸는 쪽"과 "감싸이는 쪽"이 같은 타입이라 얼마든지 겹쳐 쌓을 수 있다.
 */
public interface Beverage {

    int cost();

    String description();
}
