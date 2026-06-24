package cleancode.patterns.behavioral.strategy;

/**
 * 전략 구현 — 새벽 배송. 기본 9000원에 1kg 마다 1000원을 더한다(무게 비례).
 */
public class OvernightShipping implements ShippingFeePolicy {

    @Override
    public int fee(int weightGram) {
        return 9000 + (weightGram / 1000) * 1000;
    }
}
