package cleancode.solid.coupling;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class CouplingTest {

    @DisplayName("이메일 알림에서는 강결합(Before)과 약결합(After)의 결과가 같다")
    @Test
    void sameResultWithEmailNotifier() {
        OrderServiceBefore before = new OrderServiceBefore();
        OrderServiceAfter after = new OrderServiceAfter(new EmailNotifier());

        assertEquals(before.placeOrder("책"), after.placeOrder("책"));
    }

    @DisplayName("약결합(After)은 코드 수정 없이 SMS 알림으로 갈아 끼울 수 있다")
    @Test
    void afterCanSwapToSmsWithoutCodeChange() {
        OrderServiceAfter after = new OrderServiceAfter(new SmsNotifier());

        assertEquals("[SMS] 책 주문이 접수되었습니다", after.placeOrder("책"));
    }
}
