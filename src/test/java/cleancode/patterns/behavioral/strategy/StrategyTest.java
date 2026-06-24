package cleancode.patterns.behavioral.strategy;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class StrategyTest {

    @DisplayName("전략을 주입해 배송비 계산 알고리즘을 통째로 갈아 끼운다")
    @Test
    void strategyIsSwappable() {
        assertEquals(3000, new ShippingService(new StandardShipping()).checkout(1000));
        assertEquals(5000, new ShippingService(new ExpressShipping()).checkout(1000));
        assertEquals(10000, new ShippingService(new OvernightShipping()).checkout(1500));
    }

    @DisplayName("행동 보존: Before 의 if/switch 와 After 의 전략이 같은 배송비를 낸다")
    @Test
    void afterMatchesBefore() {
        ShippingFeeCalculatorBefore before = new ShippingFeeCalculatorBefore();

        assertEquals(before.fee("STANDARD", 500),
            new ShippingService(new StandardShipping()).checkout(500));
        assertEquals(before.fee("EXPRESS", 500),
            new ShippingService(new ExpressShipping()).checkout(500));
        assertEquals(before.fee("OVERNIGHT", 2500),
            new ShippingService(new OvernightShipping()).checkout(2500));
    }

    @DisplayName("현대 재평가: 람다로 표현한 전략 맵이 클래스 전략과 같은 값을 낸다")
    @Test
    void lambdaRegistryMatches() {
        ShippingFeeRegistry registry = new ShippingFeeRegistry();

        assertEquals(3000, registry.fee("STANDARD", 1000));
        assertEquals(5000, registry.fee("EXPRESS", 1000));
        assertEquals(10000, registry.fee("OVERNIGHT", 1500));
    }
}
