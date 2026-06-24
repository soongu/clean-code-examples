package cleancode.refactoring.hexagonal;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

/**
 * Step 7 — 헥사고날(포트 & 어댑터). 코어를 가짜 어댑터로 감싸 외부 없이 검증한다.
 */
class HexagonalTest {

    @DisplayName("결제 승인 어댑터를 끼우면 주문이 완료되고, 코어가 요청한 금액이 어댑터에 전달된다")
    @Test
    void orderCompletesWhenAdapterApproves() {
        FakePaymentAdapter adapter = new FakePaymentAdapter(true);
        OrderService service = new OrderService(adapter);

        String result = service.placeOrder(10000);

        assertEquals("주문 완료", result);
        assertEquals(10000, adapter.paidAmount());
    }

    @DisplayName("결제 거절 어댑터로 갈아 끼우면 코어 코드를 한 줄도 안 바꾸고 실패 흐름이 검증된다")
    @Test
    void orderFailsWhenAdapterRejects() {
        OrderService service = new OrderService(new FakePaymentAdapter(false));

        assertEquals("주문 실패: 결제가 거절되었습니다", service.placeOrder(10000));
    }

    @DisplayName("잘못된 금액은 포트를 호출하기도 전에 코어가 거부한다")
    @Test
    void coreRejectsInvalidAmount() {
        OrderService service = new OrderService(new FakePaymentAdapter(true));

        assertEquals("거부: 금액이 올바르지 않습니다", service.placeOrder(0));
    }
}
