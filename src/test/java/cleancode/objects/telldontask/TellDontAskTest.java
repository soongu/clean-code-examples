package cleancode.objects.telldontask;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class TellDontAskTest {

    @DisplayName("같은 주문에 대해 외부 서비스 계산과 order.total() 결과가 같다")
    @Test
    void externalCalculationMatchesOrderTotal() {
        List<LineItem> items = List.of(
                new LineItem("아메리카노", 4500, 2),
                new LineItem("케이크", 6500, 1)
        );

        OrderBefore before = new OrderBefore(items);
        OrderAfter after = new OrderAfter(items);
        CheckoutService service = new CheckoutService();

        assertEquals(service.calculateTotal(before), after.total());
    }

    @DisplayName("빈 주문의 합계는 0이다")
    @Test
    void emptyOrderTotalIsZero() {
        OrderAfter order = new OrderAfter(List.of());
        assertEquals(0, order.total());
    }

    @DisplayName("단일 항목 주문의 합계는 단가 × 수량이다")
    @Test
    void singleItemTotalEqualsUnitPriceTimesQuantity() {
        OrderAfter order = new OrderAfter(List.of(new LineItem("라떼", 5000, 3)));
        assertEquals(15000, order.total());
    }
}
