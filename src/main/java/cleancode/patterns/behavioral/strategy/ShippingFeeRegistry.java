package cleancode.patterns.behavioral.strategy;

import java.util.Map;

/**
 * 현대 재평가 — 전략은 메서드가 하나뿐인 함수형 인터페이스라, 클래스를 따로 만들지 않고
 * 람다 한 줄로 표현할 수 있다.
 *
 * StandardShipping·ExpressShipping·OvernightShipping 세 클래스 대신, "방법 → 람다"를 담은
 * 맵 하나로 같은 일을 한다. 새 배송 방법은 맵에 한 줄을 추가한다 — 클래스도, if 분기도 늘지 않는다.
 * "전략 패턴은 사실 함수 하나면 되는 자리가 많다"를 코드로 보여 주는 자리다.
 */
public class ShippingFeeRegistry {

    private static final Map<String, ShippingFeePolicy> POLICIES = Map.of(
        "STANDARD", weightGram -> 3000,
        "EXPRESS", weightGram -> 5000,
        "OVERNIGHT", weightGram -> 9000 + (weightGram / 1000) * 1000);

    public int fee(String method, int weightGram) {
        ShippingFeePolicy policy = POLICIES.get(method);
        if (policy == null) {
            throw new IllegalArgumentException("알 수 없는 배송 방법: " + method);
        }
        return policy.fee(weightGram);
    }
}
