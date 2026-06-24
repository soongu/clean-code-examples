package cleancode.refactoring.polymorphism;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

/**
 * Step 7 — 다형성으로 조건문 교체.
 * switch(Before)와 enum 다형성(After)이 모든 등급에서 같은 할인을 내면, if 지옥을 없애고도 행동은 그대로다.
 */
class PolymorphismTest {

    private final GradeDiscountBefore before = new GradeDiscountBefore();

    @DisplayName("모든 등급에서 switch 와 다형성이 같은 할인액을 낸다")
    @Test
    void polymorphismMatchesSwitch() {
        assertEquals(before.discount("REGULAR", 10000), Grade.REGULAR.discount(10000));
        assertEquals(before.discount("VIP", 10000), Grade.VIP.discount(10000));
        assertEquals(before.discount("VVIP", 10000), Grade.VVIP.discount(10000));
    }

    @DisplayName("등급별 할인율이 의도대로다 — REGULAR 0, VIP 10%, VVIP 20%")
    @Test
    void discountRatesAreCorrect() {
        assertEquals(0, Grade.REGULAR.discount(10000));
        assertEquals(1000, Grade.VIP.discount(10000));
        assertEquals(2000, Grade.VVIP.discount(10000));
    }
}
