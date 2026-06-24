package cleancode.patterns.behavioral.observer;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class ObserverTest {

    @DisplayName("After: 구독자들이 재입고를 통지받는다 (느슨한 결합)")
    @Test
    void subscribersAreNotified() {
        Product product = new Product("후드티");
        EmailObserver email = new EmailObserver();
        BadgeObserver badge = new BadgeObserver();
        product.subscribe(email);
        product.subscribe(badge);

        product.restock(10);

        assertEquals(10, product.getStock());
        assertEquals("후드티 재입고 알림: 10개", email.getLastMessage());
        assertEquals(1, badge.getRestockCount());
    }

    @DisplayName("행동 보존: Before(강결합)와 After(옵저버)가 같은 통지 결과를 낸다")
    @Test
    void afterMatchesBefore() {
        ProductBefore before = new ProductBefore();
        before.restock("후드티", 10);

        Product after = new Product("후드티");
        EmailObserver email = new EmailObserver();
        BadgeObserver badge = new BadgeObserver();
        after.subscribe(email);
        after.subscribe(badge);
        after.restock(10);

        assertEquals(before.getStock(), after.getStock());
        assertEquals(before.getEmailLog(), email.getLastMessage());
        assertEquals(before.getBadgeCount(), badge.getRestockCount());
    }
}
