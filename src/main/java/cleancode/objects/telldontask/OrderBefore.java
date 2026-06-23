package cleancode.objects.telldontask;

import java.util.List;

/**
 * Before — 묻고 꺼내서 직접 계산.
 *
 * 내부 리스트를 그대로 꺼내 주기 때문에,
 * 합산 로직이 Order 바깥(CheckoutService)에 흩어진다.
 * Order 의 내부 구조가 바뀌면 호출하는 쪽도 모두 수정해야 한다.
 */
public class OrderBefore {

    private final List<LineItem> items;

    public OrderBefore(List<LineItem> items) {
        this.items = items;
    }

    /** 내부 리스트를 그대로 노출한다. */
    public List<LineItem> getItems() {
        return items;
    }
}
