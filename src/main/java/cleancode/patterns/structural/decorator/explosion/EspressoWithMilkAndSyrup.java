package cleancode.patterns.structural.decorator.explosion;

import cleancode.patterns.structural.decorator.Beverage;

/**
 * Before — "에스프레소 + 우유 + 시럽" 조합을 위한 또 다른 전용 클래스.
 *
 * 조합 하나가 늘 때마다 클래스가 하나씩 더 생긴다. 값과 설명이 여기저기 복제되어,
 * 우유 값이 바뀌면 우유가 든 모든 클래스를 일일이 고쳐야 한다(중복).
 */
public class EspressoWithMilkAndSyrup implements Beverage {

    @Override
    public int cost() {
        return 3000 + 500 + 300;
    }

    @Override
    public String description() {
        return "에스프레소 + 우유 + 시럽";
    }
}
