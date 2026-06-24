package cleancode.patterns.behavioral.state;

/**
 * 상태(State) — "이 상태에서 무엇을 할 수 있는가"를 담는 약속.
 *
 * 각 동작은 다음 상태를 돌려준다. 할 수 없는 동작이면 예외를 던진다. 상태마다 이 약속을
 * 구현한 객체가 따로 있어, 분기(if) 대신 "지금 어떤 상태 객체인가"가 행동을 정한다.
 */
public interface OrderState {

    OrderState ship();

    OrderState deliver();

    OrderState cancel();

    String name();
}
