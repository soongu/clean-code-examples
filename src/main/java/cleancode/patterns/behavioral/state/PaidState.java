package cleancode.patterns.behavioral.state;

/**
 * 결제 완료 상태 — 배송을 시작하거나 취소할 수 있다. 배송 완료 처리는 아직 불가능하다.
 *
 * 자기 상태에서 가능한 일과 그때 넘어갈 다음 상태만 안다. 다른 상태의 사정은 모른다.
 */
public class PaidState implements OrderState {

    @Override
    public OrderState ship() {
        return new ShippedState();
    }

    @Override
    public OrderState deliver() {
        throw new IllegalStateException("아직 배송이 시작되지 않았습니다");
    }

    @Override
    public OrderState cancel() {
        return new CancelledState();
    }

    @Override
    public String name() {
        return "PAID";
    }
}
