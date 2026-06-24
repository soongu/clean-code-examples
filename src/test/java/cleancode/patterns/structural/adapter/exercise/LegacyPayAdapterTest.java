package cleancode.patterns.structural.adapter.exercise;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class LegacyPayAdapterTest {

    @DisplayName("어댑터의 pay 가 외부 requestPayment 로 변환·위임되어 같은 결과를 돌려준다")
    @Test
    void adapterDelegatesPayToRequestPayment() {
        LegacyPayAdapter adapter = new LegacyPayAdapter(new LegacyPayGateway());

        assertEquals("APPROVED-1000", adapter.pay(1000));
    }

    @DisplayName("클라이언트는 PaymentProcessor 타입에만 의존해 다형적으로 동작한다")
    @Test
    void clientDependsOnlyOnPaymentProcessor() {
        PaymentProcessor processor = new LegacyPayAdapter(new LegacyPayGateway());

        assertEquals("APPROVED-25000", processor.pay(25000));
    }
}
