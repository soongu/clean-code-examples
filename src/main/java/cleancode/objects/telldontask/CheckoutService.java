package cleancode.objects.telldontask;

/**
 * Before — 외부 서비스가 Order 의 속을 꺼내 직접 계산한다.
 *
 * "묻고 꺼내서 계산" 방식: Order 가 내부를 드러내고, 연산은 바깥에 있다.
 */
public class CheckoutService {

    public int calculateTotal(OrderBefore order) {
        int total = 0;
        for (LineItem item : order.getItems()) {
            total += item.unitPrice() * item.quantity();
        }
        return total;
    }
}
