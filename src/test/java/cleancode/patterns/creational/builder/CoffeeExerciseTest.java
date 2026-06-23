package cleancode.patterns.creational.builder;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class CoffeeExerciseTest {

    @DisplayName("[응용] 빌더로 만든 커피가 점층적 생성자와 같은 값을 가진다 — 행동 보존")
    @Test
    void builderMatchesTelescoping() {
        CoffeeBefore before = new CoffeeBefore("ESPRESSO", 2, true, false, true);
        Coffee after = Coffee.builder()
                .base("ESPRESSO")
                .shots(2)
                .iced()
                .extraSyrup()
                .build();

        assertEquals(before.base(), after.base());
        assertEquals(before.shots(), after.shots());
        assertEquals(before.isIced(), after.isIced());
        assertTrue(after.hasExtraSyrup());
    }

    @DisplayName("[응용] 빌더는 부르지 않은 항목을 기본값(샷 1·따뜻하게)으로 둔다")
    @Test
    void builderKeepsDefaults() {
        Coffee coffee = Coffee.builder()
                .base("LATTE")
                .build();

        assertEquals("LATTE", coffee.base());
        assertEquals(1, coffee.shots());
        assertFalse(coffee.isIced());
        assertFalse(coffee.isDecaf());
        assertFalse(coffee.hasExtraSyrup());
    }
}
