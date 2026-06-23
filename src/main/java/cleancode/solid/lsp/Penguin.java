package cleancode.solid.lsp;

/**
 * [심화 과제 Before] 펭귄이 Bird 를 상속하면서 fly() 를 막아 버린다(LSP 위반).
 *
 * Bird 를 기대하는 코드(fly() 로 높이를 받는 코드)에 Penguin 을 넣으면
 * 예외가 터져 부모의 약속이 깨진다 — 자식이 부모를 대신하지 못한다.
 */
public class Penguin extends Bird {

    @Override
    public int fly() {
        throw new UnsupportedOperationException("펭귄은 날 수 없습니다");
    }
}
