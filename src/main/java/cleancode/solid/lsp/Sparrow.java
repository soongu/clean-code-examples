package cleancode.solid.lsp;

/**
 * [심화 과제 After] 참새는 진짜로 나는 새 — Flyable 약속을 지킨다.
 */
public class Sparrow implements Flyable {

    @Override
    public int fly() {
        return 100;
    }
}
