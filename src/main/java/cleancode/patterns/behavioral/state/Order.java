package cleancode.patterns.behavioral.state;

/**
 * After — 현재 상태 객체 하나만 들고, 동작을 그 객체에게 위임한다(컨텍스트).
 *
 * ship·deliver·cancel 어디에도 if 분기가 없다. "지금 어떤 상태 객체인가"가 행동을 정하고,
 * 각 동작은 다음 상태 객체를 돌려받아 갈아 끼운다. 상태가 하나 늘어도 이 클래스는 바뀌지 않고,
 * 새 상태 클래스 하나만 추가하면 된다 — 흩어졌던 분기가 상태별 객체로 모인 모습이다.
 */
public class Order {

    private OrderState state = new PaidState();

    public void ship() {
        state = state.ship();
    }

    public void deliver() {
        state = state.deliver();
    }

    public void cancel() {
        state = state.cancel();
    }

    public String status() {
        return state.name();
    }
}
