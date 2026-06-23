package cleancode.patterns.creational.singleton;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class TaxCalculatorExerciseTest {

    @DisplayName("[심화] Before 는 전역 싱글톤을 세팅해야만 검증된다 — 전역 상태 의존")
    @Test
    void beforeNeedsGlobalState() {
        TaxConfig.getInstance().setRate(10);

        TaxCalculatorBefore before = new TaxCalculatorBefore();

        assertEquals(1100, before.afterTax(1000));
    }

    @DisplayName("[심화] After 는 가짜 세율을 주입해 전역 없이 격리 검증된다 — 테스트 곤란 해소")
    @Test
    void afterIsTestableWithInjection() {
        TaxCalculatorAfter after = new TaxCalculatorAfter(() -> 10);

        assertEquals(1100, after.afterTax(1000));
    }

    @DisplayName("[심화] 세율을 갈아 끼워도 전역에 새지 않는다")
    @Test
    void afterSwapsRateInIsolation() {
        TaxCalculatorAfter noTax = new TaxCalculatorAfter(() -> 0);
        TaxCalculatorAfter highTax = new TaxCalculatorAfter(() -> 25);

        assertEquals(1000, noTax.afterTax(1000));
        assertEquals(1250, highTax.afterTax(1000));
    }
}
