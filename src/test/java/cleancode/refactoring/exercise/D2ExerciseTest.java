package cleancode.refactoring.exercise;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.time.LocalTime;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

/**
 * D-2 과제 풀이 검증 — [기초] 이음새 내기 / [응용] 포트 & 어댑터.
 */
class D2ExerciseTest {

    @DisplayName("[기초] 이음새를 열면 오전 11시 인사를 가짜 Printer 로 검증할 수 있다")
    @Test
    void greetsWithMorningThroughSeam() {
        RecordingPrinter printer = new RecordingPrinter();
        Greeting greeting = new Greeting(printer);

        String message = greeting.greet("jaehoon", LocalTime.of(11, 0));

        assertEquals("좋은 아침, jaehoon님!", message);
        assertEquals(1, printer.count());
        assertEquals(message, printer.last());
    }

    @DisplayName("[기초] 정오 이후 시각을 넘기면 인사말이 바뀐다 — 값 이음새 덕분에 단언 가능")
    @Test
    void greetsWithHelloAfterNoon() {
        Greeting greeting = new Greeting(new RecordingPrinter());

        assertEquals("안녕하세요, minji님!", greeting.greet("minji", LocalTime.of(14, 0)));
    }

    @DisplayName("[응용] 주문이 성공하면 포트로 알림이 한 번 발송된다")
    @Test
    void orderSuccessSendsOneAlert() {
        FakeAlertAdapter adapter = new FakeAlertAdapter();
        OrderStockService service = new OrderStockService(adapter, 10);

        assertEquals("주문 완료", service.placeOrder(3));
        assertEquals(1, adapter.count());
    }

    @DisplayName("[응용] 재고가 부족하면 알림이 발송되지 않는다")
    @Test
    void outOfStockSendsNoAlert() {
        FakeAlertAdapter adapter = new FakeAlertAdapter();
        OrderStockService service = new OrderStockService(adapter, 2);

        assertEquals("재고 부족", service.placeOrder(5));
        assertEquals(0, adapter.count());
    }
}
