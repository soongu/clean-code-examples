package cleancode.refactoring.hexagonal;

/**
 * 코어(도메인) — 주문 처리 규칙만 담는다.
 *
 * 결제가 '어떻게' 이뤄지는지 전혀 모른다. PaymentPort 라는 약속에만 의존하기 때문에, 결제 수단이
 * 무엇으로 바뀌어도 이 코드는 손대지 않는다. 테스트할 때도 가짜 어댑터를 끼우면 외부 없이 검증된다.
 */
public class OrderService {

    private final PaymentPort paymentPort;

    public OrderService(PaymentPort paymentPort) {
        this.paymentPort = paymentPort;
    }

    public String placeOrder(int amount) {
        if (amount <= 0) {
            return "거부: 금액이 올바르지 않습니다";
        }
        boolean paid = paymentPort.pay(amount);
        return paid ? "주문 완료" : "주문 실패: 결제가 거절되었습니다";
    }
}
