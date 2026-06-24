package cleancode.patterns.behavioral.state;

/**
 * 배송 중 상태 — 배송 완료로만 넘어갈 수 있다. 다시 배송하거나 취소할 수 없다.
 */
public class ShippedState implements OrderState {

    @Override
    public OrderState ship() {
        throw new IllegalStateException("이미 배송 중입니다");
    }

    @Override
    public OrderState deliver() {
        return new DeliveredState();
    }

    @Override
    public OrderState cancel() {
        throw new IllegalStateException("배송 중인 주문은 취소할 수 없습니다");
    }

    @Override
    public String name() {
        return "SHIPPED";
    }
}
