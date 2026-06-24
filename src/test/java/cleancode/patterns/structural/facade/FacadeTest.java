package cleancode.patterns.structural.facade;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class FacadeTest {

    @DisplayName("After: 퍼사드 placeOrder 가 세 서브시스템을 올바른 인자로 부르고 결과를 조립한다")
    @Test
    void facadeCoordinatesSubsystems() {
        InventoryService inventory = new InventoryService();
        PaymentService payment = new PaymentService();
        ShippingService shipping = new ShippingService();
        OrderFacade facade = new OrderFacade(inventory, payment, shipping);

        OrderResult result = facade.placeOrder("ITEM-1", 12000, "서울시 강남구");

        assertEquals("ITEM-1", inventory.getLastCheckedItem());
        assertEquals("ITEM-1", payment.getLastItemId());
        assertEquals(12000, payment.getLastAmount());
        assertEquals("ITEM-1", shipping.getLastItemId());
        assertEquals("서울시 강남구", shipping.getLastAddress());
        assertEquals("PAY-ITEM-1", result.paymentId());
        assertEquals("TRACK-ITEM-1", result.trackingNumber());
    }

    @DisplayName("After: 재고가 없으면 결제·배송으로 진행하지 않고 예외를 던진다")
    @Test
    void facadeRejectsOutOfStock() {
        InventoryService inventory = new InventoryService();
        PaymentService payment = new PaymentService();
        ShippingService shipping = new ShippingService();
        OrderFacade facade = new OrderFacade(inventory, payment, shipping);

        assertThrows(IllegalStateException.class,
                () -> facade.placeOrder("OUT-9", 5000, "서울시 강남구"));
    }

    @DisplayName("행동 보존: 절차를 직접 짊어진 Before 와 퍼사드 After 가 같은 결과를 낸다")
    @Test
    void facadeMatchesBefore() {
        OrderClientBefore before = new OrderClientBefore(
                new InventoryService(), new PaymentService(), new ShippingService());
        OrderFacade after = new OrderFacade(
                new InventoryService(), new PaymentService(), new ShippingService());

        OrderResult beforeResult = before.placeOrder("ITEM-7", 30000, "부산시 해운대구");
        OrderResult afterResult = after.placeOrder("ITEM-7", 30000, "부산시 해운대구");

        assertEquals(beforeResult, afterResult);
    }
}
