package cleancode.patterns.structural.facade;

/**
 * After — 퍼사드. 세 서브시스템을 묶어 "주문하기" 창구 하나로 단순화한다.
 *
 * 호출부는 이제 placeOrder() 한 번만 부르면 된다. 재고 확인 → 결제 → 배송이라는 절차는
 * 이 안에 숨고, 순서가 바뀌어도 호출부는 그대로다. 퍼사드는 "한 객체를 감싸는" 어댑터와 달리,
 * 여러 객체를 묶어 복잡한 절차를 단순한 입구 뒤로 가린다.
 */
public class OrderFacade {

    private final InventoryService inventory;
    private final PaymentService payment;
    private final ShippingService shipping;

    public OrderFacade(InventoryService inventory, PaymentService payment,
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
