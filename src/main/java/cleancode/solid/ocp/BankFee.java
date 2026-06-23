package cleancode.solid.ocp;

/** 계좌 이체 — 수수료 1%. */
public class BankFee implements FeePolicy {

    @Override
    public int fee(int amount) {
        return amount * 1 / 100;
    }
}
