package cleancode.refactoring.legacy;

import java.time.LocalDate;

/**
 * After — 이음새 두 개를 열어 테스트가 가능해진 모습.
 *
 *  ① Notifier 를 생성자로 주입받는다(객체 이음새). 테스트에선 가짜 Notifier 를 끼워 진짜 발송을 막는다.
 *  ② 날짜를 파라미터로 받는다(값 이음새). 테스트에선 고정된 날짜를 넘겨 결과를 단언할 수 있다.
 * 비즈니스 로직(메시지 형식·언제 보내나)은 그대로다. 바꾼 것은 '의존성을 어디서 받느냐'뿐이다.
 */
public class OrderConfirmation {

    private final Notifier notifier;

    public OrderConfirmation(Notifier notifier) {
        this.notifier = notifier;
    }

    public String confirm(String orderId, int amount, LocalDate today) {
        String message = "주문 " + orderId + " (" + amount + "원) 확정 — " + today;
        notifier.send(message);
        return message;
    }
}
