package cleancode.patterns.creational.singleton;

/**
 * [심화 과제] After — 세율 공급자를 생성자로 주입받는다.
 *
 * 전역 상태가 사라지고(테스트에서 가짜를 끼워 격리), 의존이 생성자에 드러난다(숨은 의존 제거).
 */
public class TaxCalculatorAfter {

    private final TaxRateProvider rateProvider;

    public TaxCalculatorAfter(TaxRateProvider rateProvider) {
        this.rateProvider = rateProvider;
    }

    public int afterTax(int amount) {
        return amount + (amount * rateProvider.rate() / 100);
    }
}
