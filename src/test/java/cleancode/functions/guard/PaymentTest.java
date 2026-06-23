package cleancode.functions.guard;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class PaymentTest {

    @DisplayName("중첩 if-else 를 guard clause 로 펴도 네 분기의 결과가 모두 같다")
    @Test
    void guardClausesPreserveBranches() {
        PaymentBefore before = new PaymentBefore();
        PaymentAfter after = new PaymentAfter();

        assertEquals(before.pay(null), after.pay(null));
        assertEquals(before.pay(new Order(0, 10000, 5000)), after.pay(new Order(0, 10000, 5000)));
        assertEquals(before.pay(new Order(2, 3000, 5000)), after.pay(new Order(2, 3000, 5000)));
        assertEquals(before.pay(new Order(2, 10000, 5000)), after.pay(new Order(2, 10000, 5000)));

        assertEquals("결제 완료", after.pay(new Order(2, 10000, 5000)));
    }
}
