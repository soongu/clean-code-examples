package cleancode.refactoring.legacy;

import java.time.LocalDate;

/**
 * Before — 테스트를 짤 틈이 없는 레거시.
 *
 * 두 곳이 이음새를 막고 있다.
 *  ① new EmailSender() — 의존성을 메서드 안에서 직접 만든다. 테스트만 돌려도 진짜 메일이 나간다.
 *  ② LocalDate.now()   — 실행하는 '오늘'에 묶인다. 같은 입력이라도 날마다 다른 메시지가 나온다.
 * 그래서 "이 메서드가 올바른 메시지를 만드나"를 단언으로 확인할 방법이 없다.
 */
public class OrderConfirmationBefore {

    public String confirm(String orderId, int amount) {
        EmailSender sender = new EmailSender();
        LocalDate today = LocalDate.now();
        String message = "주문 " + orderId + " (" + amount + "원) 확정 — " + today;
        sender.send(message);
        return message;
    }
}
