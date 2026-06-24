package cleancode.patterns.behavioral.state;

/**
 * 배송 완료 상태 — 더 넘어갈 곳이 없는 종착 상태. 어떤 동작도 받지 않는다.
 */
public class DeliveredState implements OrderState {

    @Override
    public OrderState ship() {
        throw new IllegalStateException("이미 배송 완료된 주문입니다");
    }

    @Override
    public OrderState deliver() {
        throw new IllegalStateException("이미 배송 완료된 주문입니다");
    }

    @Override
    public OrderState cancel() {
        throw new IllegalStateException("배송 완료된 주문은 취소할 수 없습니다");
    }

    @Override
    public String name() {
        return "DELIVERED";
    }
}
