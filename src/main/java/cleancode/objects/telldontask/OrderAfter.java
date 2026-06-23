package cleancode.objects.telldontask;

import java.util.List;

/**
 * After — 시켜라, 묻지 말고.
 *
 * 합산 로직이 Order 안에 있다.
 * 호출부는 order.total() 한 줄만 알면 된다.
 * 내부 구조(List, 계산 방식)가 바뀌어도 호출부는 영향받지 않는다.
 */
public class OrderAfter {

    private final List<LineItem> items;

    public OrderAfter(List<LineItem> items) {
        this.items = items;
    }

    /** 합계를 직접 계산해 돌려준다. 내부를 꺼내 주지 않는다. */
    public int total() {
        int total = 0;
        for (LineItem item : items) {
            total += item.unitPrice() * item.quantity();
        }
        return total;
    }
}
