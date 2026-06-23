package cleancode.functions.onething;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class OrderTotalTest {

    @DisplayName("한 가지 일만 하도록 함수를 쪼개도 모든 주문의 합계는 그대로다")
    @Test
    void splittingResponsibilitiesPreservesTotal() {
        List<Order> orders = List.of(
                new Order(List.of(10000, 20000)),
                new Order(List.of(50000)),
                new Order(List.of(30000, 19999)),
                new Order(List.of(30000, 20000)),
                new Order(List.of())
        );

        OrderTotalBefore before = new OrderTotalBefore();
        OrderTotalAfter after = new OrderTotalAfter();
        for (Order order : orders) {
            assertEquals(before.total(order), after.total(order));
        }
    }
}
