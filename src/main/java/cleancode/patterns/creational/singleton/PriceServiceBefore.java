package cleancode.patterns.creational.singleton;

/**
 * Before — 전역 싱글톤을 메서드 안에서 직접 끌어다 쓴다.
 *
 * Settings.getInstance() 를 코드 한가운데서 부르는 순간, 이 서비스는 그 전역 객체에
 * 단단히 묶인다(강결합). 생성자만 봐서는 이 클래스가 Settings 에 의존한다는 사실이
 * 드러나지 않는다(숨은 의존). 테스트에서 부가세율을 바꾸려면 전역 상태를 직접 건드리는
 * 수밖에 없고, 그 변경은 다음 테스트로 새어 나간다 — 싱글톤이 테스트를 막는 전형이다.
 */
public class PriceServiceBefore {

    public int finalPrice(int price) {
        Settings settings = Settings.getInstance();
        int vatRate = Integer.parseInt(settings.get("vatRate"));
        return price + (price * vatRate / 100);
    }
}
