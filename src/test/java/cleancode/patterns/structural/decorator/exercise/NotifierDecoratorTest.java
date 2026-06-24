package cleancode.patterns.structural.decorator.exercise;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class NotifierDecoratorTest {

    @DisplayName("데코레이터를 겹겹이 감싼 순서대로 태그가 누적된다")
    @Test
    void tagsAccumulateInWrappingOrder() {
        Notifier notifier =
                new LoggingDecorator(new TimestampDecorator(new PlainNotifier()));

        assertEquals("[로그][시각][알림] 안녕", notifier.notify("안녕"));
    }

    @DisplayName("행동 보존: 조합 클래스(Before)와 데코레이터(After)가 같은 문자열을 낸다")
    @Test
    void decoratorMatchesCombinedClass() {
        Notifier before = new LoggingTimestampNotifier();
        Notifier after =
                new LoggingDecorator(new TimestampDecorator(new PlainNotifier()));

        assertEquals(before.notify("안녕"), after.notify("안녕"));
    }
}
