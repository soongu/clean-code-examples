package cleancode.patterns.structural.decorator;

import static org.junit.jupiter.api.Assertions.assertEquals;

import cleancode.patterns.structural.decorator.explosion.EspressoBefore;
import cleancode.patterns.structural.decorator.explosion.EspressoWithMilk;
import cleancode.patterns.structural.decorator.explosion.EspressoWithMilkAndSyrup;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class DecoratorTest {

    @DisplayName("After: 데코레이터를 겹겹이 감쌀수록 값이 누적된다 (3000 → 3500 → 3800)")
    @Test
    void costAccumulatesAsDecoratorsWrap() {
        Beverage espresso = new Espresso();
        assertEquals(3000, espresso.cost());

        Beverage withMilk = new MilkDecorator(espresso);
        assertEquals(3500, withMilk.cost());

        Beverage withMilkAndSyrup = new SyrupDecorator(withMilk);
        assertEquals(3800, withMilkAndSyrup.cost());
    }

    @DisplayName("After: 설명도 감싼 순서대로 누적된다")
    @Test
    void descriptionAccumulatesAsDecoratorsWrap() {
        Beverage beverage = new SyrupDecorator(new MilkDecorator(new Espresso()));

        assertEquals(3800, beverage.cost());
        assertEquals("에스프레소 + 우유 + 시럽", beverage.description());
    }

    @DisplayName("행동 보존: 조합 클래스(Before)와 데코레이터(After)가 같은 값·설명을 낸다")
    @Test
    void decoratorMatchesExplosionClasses() {
        Beverage espressoBefore = new EspressoBefore();
        Beverage espressoAfter = new Espresso();
        assertEquals(espressoBefore.cost(), espressoAfter.cost());
        assertEquals(espressoBefore.description(), espressoAfter.description());

        Beverage milkBefore = new EspressoWithMilk();
        Beverage milkAfter = new MilkDecorator(new Espresso());
        assertEquals(milkBefore.cost(), milkAfter.cost());
        assertEquals(milkBefore.description(), milkAfter.description());

        Beverage bothBefore = new EspressoWithMilkAndSyrup();
        Beverage bothAfter = new SyrupDecorator(new MilkDecorator(new Espresso()));
        assertEquals(bothBefore.cost(), bothAfter.cost());
        assertEquals(bothBefore.description(), bothAfter.description());
    }
}
