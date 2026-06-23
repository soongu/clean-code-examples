package cleancode.objects.demeter;

/**
 * After — 각 객체는 자기 이웃에게만 한 번 묻는다.
 *
 * 호출부는 order.shipToCity() 한 줄로 배송 도시를 얻는다.
 * Order → Customer → Address 로 위임이 전파되지만,
 * 각 단계에서 점(.)은 딱 하나씩만 쓴다.
 */
public class OrderAfter {

    private final Customer customer;

    public OrderAfter(Customer customer) {
        this.customer = customer;
    }

    /**
     * 배송 도시를 반환한다.
     * Order 는 Customer 에게만 묻는다. Address 를 직접 꺼내지 않는다.
     */
    public String shipToCity() {
        return customer.cityForShipping();
    }
}
