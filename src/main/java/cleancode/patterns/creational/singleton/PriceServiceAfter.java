package cleancode.patterns.creational.singleton;

/**
 * After — 필요한 것(부가세율 공급자)을 생성자로 주입받는다(B-2 의 DIP·DI).
 *
 * 이제 의존이 생성자에 드러나고(숨은 의존이 사라짐), 전역 상태에 매달리지 않는다.
 * 진짜 앱에서는 시작 지점(컴포지션 루트)에서 인스턴스를 하나 만들어 주입하면 되고,
 * 테스트에서는 가짜 공급자(() -> 10)를 끼워 격리된 채로 검증할 수 있다.
 *
 * "하나만 둔다"는 이점은 컴포지션 루트가 챙기고, "전역으로 아무 데서나 꺼내 쓴다"는
 * 해악만 떼어 냈다 — 싱글톤 안티패턴의 현대적 대안이다.
 */
public class PriceServiceAfter {

    private final RateProvider rateProvider;

    public PriceServiceAfter(RateProvider rateProvider) {
        this.rateProvider = rateProvider;
    }

    public int finalPrice(int price) {
        return price + (price * rateProvider.vatRate() / 100);
    }
}
