package cleancode.solid.dip;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class DipTest {

    @DisplayName("주문을 저장하면 주문 수가 Before/After 가 같다(행동 보존)")
    @Test
    void sameCountingBehavior() {
        OrderServiceBefore before = new OrderServiceBefore();
        OrderServiceAfter after = new OrderServiceAfter(new InMemoryOrderRepository());

        before.place("책");
        before.place("펜");
        after.place("책");
        after.place("펜");

        assertEquals(before.orderCount(), after.orderCount());
    }

    @DisplayName("After 는 테스트용 가짜 저장소를 바깥에서 끼워 넣을 수 있다(의존성 주입)")
    @Test
    void afterAcceptsInjectedFakeRepository() {
        List<String> saved = new ArrayList<>();
        OrderRepository fake = new OrderRepository() {
            @Override
            public void save(String item) {
                saved.add(item);
            }

            @Override
            public int count() {
                return saved.size();
            }
        };

        OrderServiceAfter after = new OrderServiceAfter(fake);
        after.place("노트");

        assertEquals(1, after.orderCount());
        assertEquals("노트", saved.get(0));
    }
}
