package cleancode.patterns.creational.factorymethod;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class FactoryMethodTest {

    @DisplayName("Before: 흩뿌린 if/new 도 같은 결과를 내지만 생성 분기가 호출부에 박혀 있다")
    @Test
    void beforeWorksButScattersNew() {
        NotificationServiceBefore service = new NotificationServiceBefore();

        assertEquals("[이메일] 안녕하세요", service.notify("EMAIL", "안녕하세요"));
        assertEquals("[문자] 안녕하세요", service.notify("SMS", "안녕하세요"));
        assertEquals("[푸시] 안녕하세요", service.notify("PUSH", "안녕하세요"));
    }

    @DisplayName("After: 팩토리가 생성을 도맡고 서비스에는 new 가 없다 — 결과는 Before 와 동일")
    @Test
    void factoryCentralizesCreation() {
        NotificationServiceAfter service = new NotificationServiceAfter(new NotifierFactory());

        assertEquals("[이메일] 안녕하세요", service.notify("EMAIL", "안녕하세요"));
        assertEquals("[문자] 안녕하세요", service.notify("SMS", "안녕하세요"));
        assertEquals("[푸시] 안녕하세요", service.notify("PUSH", "안녕하세요"));
    }

    @DisplayName("팩토리는 알 수 없는 채널에 명확한 예외를 던진다")
    @Test
    void factoryRejectsUnknownChannel() {
        NotifierFactory factory = new NotifierFactory();

        assertThrows(IllegalArgumentException.class, () -> factory.create("FAX"));
    }
}
