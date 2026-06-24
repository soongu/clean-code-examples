package cleancode.patterns.structural.decorator.explosion;

import cleancode.patterns.structural.decorator.Beverage;

/**
 * Before — 조합마다 클래스를 따로 만드는 방식의 출발점(기본 음료).
 *
 * 여기까지는 단순하다. 문제는 "우유를 더한 것", "우유와 시럽을 더한 것"처럼 조합이
 * 늘 때마다 새 클래스를 계속 만들어야 한다는 데서 터진다(아래 두 클래스 참고).
 */
public class EspressoBefore implements Beverage {

    @Override
    public int cost() {
        return 3000;
    }

    @Override
    public String description() {
        return "에스프레소";
    }
}
