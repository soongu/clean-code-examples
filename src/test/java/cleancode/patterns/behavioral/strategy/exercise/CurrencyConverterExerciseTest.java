package cleancode.patterns.behavioral.strategy.exercise;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.HashMap;
import java.util.Map;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class CurrencyConverterExerciseTest {

    @DisplayName("행동 보존: Before if 와 전략(클래스)이 같은 환율 변환 결과를 낸다")
    @Test
    void afterMatchesBefore() {
        CurrencyConverterBefore before = new CurrencyConverterBefore();
        CurrencyConverter after = new CurrencyConverter(Map.of(
            "USD", new UsdExchange(),
            "EUR", new EurExchange(),
            "JPY", new JpyExchange()));

        assertEquals(before.toKrw("USD", 10), after.toKrw("USD", 10));
        assertEquals(before.toKrw("EUR", 10), after.toKrw("EUR", 10));
        assertEquals(before.toKrw("JPY", 10000), after.toKrw("JPY", 10000));
    }

    @DisplayName("람다 전략으로도 같은 값을 내고, 새 통화는 맵에 한 줄로 추가된다 (OCP)")
    @Test
    void lambdaStrategyAndExtension() {
        Map<String, ExchangePolicy> policies = new HashMap<>();
        policies.put("USD", amount -> amount * 1300);
        policies.put("EUR", amount -> amount * 1400);
        CurrencyConverter converter = new CurrencyConverter(policies);

        assertEquals(13000, converter.toKrw("USD", 10));

        // 새 통화 = 맵에 한 줄. 기존 코드는 건드리지 않는다.
        policies.put("GBP", amount -> amount * 1600);
        assertEquals(16000, converter.toKrw("GBP", 10));
    }
}
