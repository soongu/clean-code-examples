package cleancode.solid.ocp;

/**
 * [응용 과제 After] 어떤 결제 수단인지 모른 채 FeePolicy 약속에만 기댄다.
 *
 * 새 수단(KAKAO)이 생겨도 이 메서드는 한 줄도 바뀌지 않는다.
 */
public class FeeCalculatorAfter {

    public int fee(FeePolicy policy, int amount) {
        return policy.fee(amount);
    }
}
