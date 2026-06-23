package cleancode.solid.ocp;

/** 카드 결제 — 수수료 3%. */
public class CardFee implements FeePolicy {

    @Override
    public int fee(int amount) {
        return amount * 3 / 100;
    }
}
