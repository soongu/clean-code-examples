package cleancode.patterns.behavioral.state;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class StateTest {

    @DisplayName("After: 결제완료 → 배송중 → 배송완료로 상태가 전이된다")
    @Test
    void stateTransitions() {
        Order order = new Order();
        assertEquals("PAID", order.status());

        order.ship();
        assertEquals("SHIPPED", order.status());

        order.deliver();
        assertEquals("DELIVERED", order.status());
    }

    @DisplayName("After: 배송 중인 주문은 취소할 수 없다 (상태가 막는다)")
    @Test
    void cannotCancelShipped() {
        Order order = new Order();
        order.ship();

        assertThrows(IllegalStateException.class, order::cancel);
    }

    @DisplayName("행동 보존: Before(if 중복)와 After(상태 객체)가 같은 전이·예외를 낸다")
    @Test
    void afterMatchesBefore() {
        OrderBefore before = new OrderBefore();
        Order after = new Order();

        before.ship();
        after.ship();
        assertEquals(before.status(), after.status());

        assertThrows(IllegalStateException.class, before::cancel);
        assertThrows(IllegalStateException.class, after::cancel);
    }
}
