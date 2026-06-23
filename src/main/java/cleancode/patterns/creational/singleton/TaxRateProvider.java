package cleancode.patterns.creational.singleton;

/**
 * [심화 과제] 세율을 알려 주는 약속(추상). 진짜 설정이든 테스트용 가짜든 끼울 수 있다.
 */
public interface TaxRateProvider {

    int rate();
}
