package cleancode.patterns.structural.decorator;

/**
 * 추상 데코레이터 — 음료를 "필드로 감싸고(has-a)" 기본 동작을 그대로 안쪽에 넘긴다.
 *
 * 자신도 Beverage 이면서, 또 다른 Beverage 하나를 품는다. 그래서 데코레이터가 데코레이터를
 * 감쌀 수 있다(겹겹이 쌓기). 구체 데코레이터는 이 위임 결과에 자기 몫만 더하면 된다 —
 * B-2 에서 본 상속 대신 컴포지션(위임)이 패턴으로 굳어진 모습이다.
 */
public abstract class BeverageDecorator implements Beverage {

    protected final Beverage base;

    protected BeverageDecorator(Beverage base) {
        this.base = base;
    }

    @Override
    public int cost() {
        return base.cost();
    }

    @Override
    public String description() {
        return base.description();
    }
}
