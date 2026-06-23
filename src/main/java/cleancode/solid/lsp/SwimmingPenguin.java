package cleancode.solid.lsp;

/**
 * [심화 과제 After] 펭귄은 Flyable 을 구현하지 않는다 — 날라는 약속을 애초에 하지 않는다.
 *
 * 대신 자기가 정말 할 수 있는 일(수영)만 가진다.
 * 나는 코드는 이 타입을 받을 수 없으니, 부모 약속을 깰 일 자체가 없다.
 */
public class SwimmingPenguin {

    public int swim() {
        return 50;
    }
}
