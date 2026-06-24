package cleancode.refactoring.legacy;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.time.LocalDate;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

/**
 * Step 2 — 이음새를 연 뒤에야 비로소 짤 수 있게 된 테스트.
 *
 * Before(OrderConfirmationBefore)는 진짜 발송과 '오늘'에 묶여 이런 단언이 불가능했다. 이음새 두 개
 * (Notifier 주입·날짜 파라미터)를 열자, 가짜 Notifier 를 끼우고 고정된 날짜를 넘겨 결과를 검증할 수 있다.
 */
class OrderConfirmationTest {

    @DisplayName("이음새를 열면 가짜 Notifier 로 발송 메시지를 검증할 수 있다")
    @Test
    void confirmSendsFormattedMessageThroughSeam() {
        RecordingNotifier notifier = new RecordingNotifier();
        OrderConfirmation confirmation = new OrderConfirmation(notifier);

        String message = confirmation.confirm("A100", 10000, LocalDate.of(2026, 6, 24));

        assertEquals("주문 A100 (10000원) 확정 — 2026-06-24", message);
        assertEquals(1, notifier.sentCount());
        assertEquals(message, notifier.lastMessage());
    }

    @DisplayName("날짜 이음새 덕분에 같은 입력은 언제 돌려도 같은 메시지를 낸다")
    @Test
    void messageIsDeterministicWithInjectedDate() {
        OrderConfirmation confirmation = new OrderConfirmation(new RecordingNotifier());

        String first = confirmation.confirm("B200", 5000, LocalDate.of(2026, 1, 1));
        String second = confirmation.confirm("B200", 5000, LocalDate.of(2026, 1, 1));

        assertEquals(first, second);
    }
}
