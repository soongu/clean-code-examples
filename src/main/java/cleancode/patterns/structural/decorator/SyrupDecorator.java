package cleancode.patterns.structural.decorator;

/**
 * 구체 데코레이터 — 감싼 음료의 값에 300 을, 설명에 " + 시럽"을 더한다.
 *
 * 우유 데코레이터와 똑같은 구조다. 자기 몫(시럽)만 알고 나머지는 안쪽에 위임한다.
 */
public class SyrupDecorator extends BeverageDecorator {

    public SyrupDecorator(Beverage base) {
        super(base);
    }

    @Override
    public int cost() {
        return base.cost() + 300;
    }

    @Override
    public String description() {
        return base.description() + " + 시럽";
    }
}
