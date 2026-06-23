package cleancode.patterns.creational.singleton;

/**
 * [심화 과제] Before — 세율을 전역 싱글톤에서 직접 꺼내 쓴다(강결합·숨은 의존·테스트 곤란).
 */
public class TaxCalculatorBefore {

    public int afterTax(int amount) {
        TaxConfig config = TaxConfig.getInstance();
        int rate = config.getRate();
        return amount + (amount * rate / 100);
    }
}
