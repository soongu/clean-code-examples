package cleancode.patterns.creational.singleton;

/**
 * 부가세율을 알려 주는 약속(추상). 진짜 설정에서 읽든, 테스트용 가짜로 주든 상관없다.
 *
 * 메서드가 하나뿐인 인터페이스라 람다나 메서드 참조로도 구현할 수 있다(함수형 인터페이스).
 */
public interface RateProvider {

    int vatRate();
}
