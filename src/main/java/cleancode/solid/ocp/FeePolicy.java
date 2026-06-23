package cleancode.solid.ocp;

/**
 * [응용 과제 After] 수수료 계산의 확장점.
 *
 * 새 결제 수단은 이 인터페이스를 구현한 클래스를 "추가"하면 끝.
 */
public interface FeePolicy {

    int fee(int amount);
}
