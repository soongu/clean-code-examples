package cleancode.patterns.structural.decorator;

/**
 * 구체 컴포넌트 — 아무것도 더하지 않은 기본 음료. 데코레이터가 감쌀 가장 안쪽 알맹이다.
 */
public class Espresso implements Beverage {

    @Override
    public int cost() {
        return 3000;
    }

    @Override
    public String description() {
        return "에스프레소";
    }
}
