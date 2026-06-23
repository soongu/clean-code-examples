package cleancode.objects.demeter;

/**
 * Before — 기차 충돌(train wreck).
 *
 * 배송 라벨을 만들 때 order.getCustomer().getAddress().getCity() 처럼
 * 점(.)을 세 번 이어 가며 내부 구조를 훑는다.
 * Order 가 Customer 를 알고, Customer 가 Address 를 알고,
 * Address 가 city 를 안다는 사실을 호출부가 모두 알아야 한다.
 */
public class OrderBefore {

    private final Customer customer;

    public OrderBefore(Customer customer) {
        this.customer = customer;
    }

    /** 내부 고객 객체를 그대로 꺼내 준다. */
    public Customer getCustomer() {
        return customer;
    }
}
