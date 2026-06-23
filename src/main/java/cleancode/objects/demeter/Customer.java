package cleancode.objects.demeter;

/**
 * 고객 — 이름과 주소를 가진다.
 */
public class Customer {

    private final String name;
    private final Address address;

    public Customer(String name, Address address) {
        this.name = name;
        this.address = address;
    }

    public String name() {
        return name;
    }

    /**
     * After: 배송 도시를 알려달라는 요청에 응한다.
     * Customer 는 자신의 Address 에게 위임하고, 직접 노출하지 않는다.
     */
    public String cityForShipping() {
        return address.city();
    }
}
