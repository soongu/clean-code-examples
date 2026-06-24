package cleancode.patterns.behavioral.strategy;

/**
 * 전략 구현 — 일반 배송. 무게와 상관없이 정액 3000원.
 */
public class StandardShipping implements ShippingFeePolicy {

    @Override
    public int fee(int weightGram) {
        return 3000;
    }
}
