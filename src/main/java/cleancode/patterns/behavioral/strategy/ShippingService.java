package cleancode.patterns.behavioral.strategy;

/**
 * After — 전략을 주입받아 쓰는 자리(컨텍스트).
 *
 * 어떤 배송 방법인지 if 로 따지지 않는다. 생성 시점에 전략 하나를 받아 두고, checkout 은
 * 그 전략에게 계산을 맡길 뿐이다. 새 배송 방법이 생겨도 이 클래스는 한 줄도 바뀌지 않는다
 * — 확장에는 열려 있고 수정에는 닫혀 있다(B-1 의 OCP 가 패턴으로 돌아온 모습).
 */
public class ShippingService {

    private final ShippingFeePolicy policy;

    public ShippingService(ShippingFeePolicy policy) {
        this.policy = policy;
    }

    public int checkout(int weightGram) {
        return policy.fee(weightGram);
    }
}
