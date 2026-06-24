package cleancode.patterns.structural.decorator.explosion;

import cleancode.patterns.structural.decorator.Beverage;

/**
 * Before — "에스프레소 + 우유" 조합을 위한 전용 클래스.
 *
 * 우유를 더했을 뿐인데 클래스가 하나 늘었다. 토핑이 N 종이면 조합은 2의 N 제곱으로 불어나,
 * 클래스 수가 폭발한다. 데코레이터는 이 폭발을 "겹겹이 감싸기"로 없앤다.
 */
public class EspressoWithMilk implements Beverage {

    @Override
    public int cost() {
        return 3000 + 500;
    }

    @Override
    public String description() {
        return "에스프레소 + 우유";
    }
}
