package cleancode.patterns.behavioral.strategy;

/**
 * 전략 구현 — 빠른 배송. 정액 5000원.
 */
public class ExpressShipping implements ShippingFeePolicy {

    @Override
    public int fee(int weightGram) {
        return 5000;
    }
}
