package cleancode.solid.ocp;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class OcpTest {

    private final DiscountCalculatorBefore before = new DiscountCalculatorBefore();
    private final DiscountCalculatorAfter after = new DiscountCalculatorAfter();

    @DisplayName("GOLD 등급: if-else 분기(Before)와 다형성(After)의 할인가가 같다")
    @Test
    void goldMatches() {
        assertEquals(before.discountedPrice("GOLD", 10_000),
                after.discountedPrice(new GoldDiscount(), 10_000));
    }

    @DisplayName("SILVER 등급: Before 와 After 의 할인가가 같다")
    @Test
    void silverMatches() {
        assertEquals(before.discountedPrice("SILVER", 10_000),
                after.discountedPrice(new SilverDiscount(), 10_000));
    }

    @DisplayName("BRONZE 등급: Before 와 After 의 할인가가 같다")
    @Test
    void bronzeMatches() {
        assertEquals(before.discountedPrice("BRONZE", 10_000),
                after.discountedPrice(new BronzeDiscount(), 10_000));
    }

    @DisplayName("등급 없음: Before 와 After 모두 정가 그대로다")
    @Test
    void noGradeMatches() {
        assertEquals(before.discountedPrice("NONE", 10_000),
                after.discountedPrice(new NoDiscount(), 10_000));
    }
}
