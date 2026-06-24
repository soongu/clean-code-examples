package cleancode.patterns.structural.decorator;

/**
 * 구체 데코레이터 — 감싼 음료의 값에 500 을, 설명에 " + 우유"를 더한다.
 *
 * 자기 일은 "우유 한 가지만" 안다. 안쪽이 무엇이든(에스프레소든, 시럽을 더한 음료든)
 * base 에게 묻고 그 결과에 자기 몫만 얹는다. 그래서 조합마다 새 클래스를 만들 필요가 없다.
 */
public class MilkDecorator extends BeverageDecorator {

    public MilkDecorator(Beverage base) {
        super(base);
    }

    @Override
    public int cost() {
        return base.cost() + 500;
    }

    @Override
    public String description() {
        return base.description() + " + 우유";
    }
}
