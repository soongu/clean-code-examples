package cleancode.solid.lsp;

/**
 * [심화 과제 After] "날 수 있다"를 별도의 약속으로 분리한다.
 *
 * 나는 능력은 모든 새의 공통 약속이 아니므로, 진짜 나는 새만 이 약속을 구현한다.
 * fly() 로 높이를 기대하는 코드는 Flyable 만 받으면 LSP 위반이 생길 수 없다.
 */
public interface Flyable {

    int fly();
}
