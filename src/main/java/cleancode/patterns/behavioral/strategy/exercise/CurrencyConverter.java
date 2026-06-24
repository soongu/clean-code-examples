package cleancode.patterns.behavioral.strategy.exercise;

import java.util.Map;

/**
 * 과제 [기초] After — 통화 → 전략 맵을 받아 위임한다. if 분기가 없다.
 *
 * 전략을 클래스로 넣든 람다로 넣든 이 클래스는 그대로다. 새 통화는 맵에 한 줄을 더하면 되고,
 * 이 변환기와 기존 전략들은 한 줄도 바뀌지 않는다(OCP).
 */
public class CurrencyConverter {

    private final Map<String, ExchangePolicy> policies;

    public CurrencyConverter(Map<String, ExchangePolicy> policies) {
        this.policies = policies;
    }

    public long toKrw(String currency, long amount) {
        ExchangePolicy policy = policies.get(currency);
        if (policy == null) {
            throw new IllegalArgumentException("지원하지 않는 통화: " + currency);
        }
        return policy.toKrw(amount);
    }
}
