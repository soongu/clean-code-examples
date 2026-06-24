package cleancode.patterns.behavioral.observer.exercise;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class OrderObserverExerciseTest {

    @DisplayName("After: 구독한 후처리들이 주문 완료를 통지받는다 (느슨한 결합)")
    @Test
    void observersAreNotified() {
        OrderService service = new OrderService();
        InventoryObserver inventory = new InventoryObserver();
        PointObserver point = new PointObserver();
        service.subscribe(inventory);
        service.subscribe(point);

        service.complete("ORDER-1");

        assertEquals("ORDER-1 재고 차감", inventory.getLastHandled());
        assertEquals("ORDER-1 포인트 적립", point.getLastHandled());
    }

    @DisplayName("새 후처리(쿠폰)를 추가해도 발행자 코드는 바뀌지 않는다")
    @Test
    void newObserverWithoutChangingPublisher() {
        OrderService service = new OrderService();
        InventoryObserver inventory = new InventoryObserver();
        service.subscribe(inventory);

        // 쿠폰 발급 후처리를 람다 구독자로 즉석에서 추가 — OrderService 는 그대로다
        StringBuilder couponLog = new StringBuilder();
        service.subscribe(orderId -> couponLog.append(orderId).append(" 쿠폰 발급"));

        service.complete("ORDER-2");

        assertEquals("ORDER-2 재고 차감", inventory.getLastHandled());
        assertEquals("ORDER-2 쿠폰 발급", couponLog.toString());
    }
}
