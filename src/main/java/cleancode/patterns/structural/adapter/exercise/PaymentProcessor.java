package cleancode.patterns.structural.adapter.exercise;

/**
 * 우리 코드가 기대하는 약속(타깃). 금액을 받아 결제하고 결과 문자열을 돌려준다.
 *
 * 우리 애플리케이션은 이 인터페이스에만 의존한다. 그 뒤에 어떤 결제사가 있든 호출부는 모른다.
 */
public interface PaymentProcessor {

    String pay(int amount);
}
