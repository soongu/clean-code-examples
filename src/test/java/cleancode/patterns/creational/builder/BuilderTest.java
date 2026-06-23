package cleancode.patterns.creational.builder;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class BuilderTest {

    @DisplayName("Before: 점층적 생성자는 boolean 을 순서대로 줄 세워야 같은 피자가 된다")
    @Test
    void beforeNeedsPositionalBooleans() {
        PizzaBefore pizza = new PizzaBefore(12, true, false, true, false, true);

        assertEquals(12, pizza.size());
        assertTrue(pizza.hasCheese());
        assertTrue(pizza.hasBacon());
    }

    @DisplayName("After: 빌더는 넣을 토핑만 이름을 불러 조립하고, 결과는 Before 와 같다")
    @Test
    void builderNamesEachTopping() {
        Pizza pizza = Pizza.builder()
                .size(12)
                .cheese()
                .mushroom()
                .bacon()
                .build();

        assertEquals(12, pizza.size());
        assertTrue(pizza.hasCheese());
        assertTrue(pizza.hasMushroom());
        assertTrue(pizza.hasBacon());
    }

    @DisplayName("빌더는 부르지 않은 토핑을 기본값(없음)으로 두고 기본 크기를 들고 있다")
    @Test
    void builderKeepsDefaults() {
        Pizza pizza = Pizza.builder()
                .cheese()
                .build();

        assertEquals(12, pizza.size());
        assertTrue(pizza.hasCheese());
        assertFalse(pizza.hasMushroom());
        assertFalse(pizza.hasBacon());
    }
}
