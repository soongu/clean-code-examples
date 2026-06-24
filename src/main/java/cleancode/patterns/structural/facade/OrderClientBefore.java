package cleancode.patterns.structural.facade;

/**
 * Before — 클라이언트가 세 서브시스템의 호출 순서와 조율을 직접 짊어진다.
 *
 * 재고 확인 → 결제 → 배송이라는 절차가 호출부 한가운데에 노출되어 있다. 주문을 거는 화면이
 * 여럿이면 이 절차가 곳곳에 복제되고, 순서가 바뀌면 모든 곳을 고쳐야 한다.
 * 호출부가 "주문하고 싶다"가 아니라 "재고를 보고, 결제를 하고, 배송을 부른다"를 알아 버렸다.
 */
public class OrderClientBefore {

    private final InventoryService inventory;
    private final PaymentService payment;
    private final ShippingService shipping;

    public OrderClientBefore(InventoryService inventory, PaymentService payment,
            ShippingService shipping) {
        this.inventory = inventory;
        this.payment = payment;
        this.shipping = shipping;
    }

    public OrderResult placeOrder(String itemId, int amount, String address) {
        if (!inventory.inStock(itemId)) {
            throw new IllegalStateException("품절된 상품입니다: " + itemId);
        }
        String paymentId = payment.charge(itemId, amount);
        String trackingNumber = shipping.ship(itemId, address);
        return new OrderResult(paymentId, trackingNumber);
    }
}
