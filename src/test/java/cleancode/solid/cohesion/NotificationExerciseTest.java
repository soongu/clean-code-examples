package cleancode.solid.cohesion;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class NotificationExerciseTest {

    @DisplayName("[기초 과제] 쪼개도 본문 포맷 결과는 그대로다")
    @Test
    void bodyIsPreserved() {
        NotificationManager before = new NotificationManager("주문이 완료되었습니다", "user@test.com");
        NotificationBody body = new NotificationBody("주문이 완료되었습니다");

        assertEquals(before.formatBody(), body.format());
    }

    @DisplayName("[기초 과제] 쪼개도 이메일 유효성 판정은 그대로다")
    @Test
    void emailValidationIsPreserved() {
        NotificationManager before = new NotificationManager("hi", "user@test.com");
        EmailValidator validator = new EmailValidator("user@test.com");

        assertEquals(before.isValidEmail(), validator.isValid());
    }
}
