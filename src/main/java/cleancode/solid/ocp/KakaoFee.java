package cleancode.solid.ocp;

/** 카카오페이 — 수수료 2%. (기존 코드를 고치지 않고 새로 추가한 결제 수단) */
public class KakaoFee implements FeePolicy {

    @Override
    public int fee(int amount) {
        return amount * 2 / 100;
    }
}
