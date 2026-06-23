package cleancode.objects.demeter;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class DemeterTest {

    @DisplayName("기차 충돌 방식과 위임 방식이 같은 도시를 반환한다")
    @Test
    void trainWreckAndDelegationReturnSameCity() {
        Address address = new Address("서울", "강남대로 123");
        Customer customer = new Customer("김민지", address);

        OrderBefore before = new OrderBefore(customer);
        OrderAfter after = new OrderAfter(customer);

        // Before: order.getCustomer().getAddress().city() — 점 세 개(기차 충돌)
        String cityViaChain = before.getCustomer().getAddress().city();

        // After: order.shipToCity() — 점 하나
        String cityViaDelegation = after.shipToCity();

        assertEquals(cityViaChain, cityViaDelegation);
    }

    @DisplayName("shipToCity 는 Address 의 city 를 올바르게 반환한다")
    @Test
    void shipToCityReturnsCorrectCity() {
        Address address = new Address("부산", "해운대로 45");
        Customer customer = new Customer("이준호", address);
        OrderAfter order = new OrderAfter(customer);

        assertEquals("부산", order.shipToCity());
    }
}
