package cleancode.patterns.creational.singleton;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class SingletonAlternativeTest {

    @DisplayName("Before: 전역 싱글톤에 직접 매달려, 테스트하려면 전역 상태를 직접 세팅해야 한다")
    @Test
    void beforeReliesOnGlobalState() {
        Settings.getInstance().set("vatRate", "10");

        PriceServiceBefore service = new PriceServiceBefore();

        assertEquals(1100, service.finalPrice(1000));
    }

    @DisplayName("After: 가짜 공급자를 주입해 전역 없이 격리된 채로 검증한다")
    @Test
    void afterIsTestableWithInjectedFake() {
        PriceServiceAfter service = new PriceServiceAfter(() -> 10);

        assertEquals(1100, service.finalPrice(1000));
    }

    @DisplayName("After: 다른 세율을 주입하면 그대로 갈아 끼워진다 — 전역 상태에 묶이지 않는다")
    @Test
    void afterSwapsRateFreely() {
        PriceServiceAfter zeroVat = new PriceServiceAfter(() -> 0);
        PriceServiceAfter highVat = new PriceServiceAfter(() -> 20);

        assertEquals(1000, zeroVat.finalPrice(1000));
        assertEquals(1200, highVat.finalPrice(1000));
    }
}
