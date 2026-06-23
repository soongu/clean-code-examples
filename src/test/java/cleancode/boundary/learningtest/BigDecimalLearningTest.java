package cleancode.boundary.learningtest;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.math.BigDecimal;
import java.math.RoundingMode;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

/**
 * 학습 테스트 — 우리가 만들지 않은 외부(JDK 표준 라이브러리)의
 * BigDecimal 동작을 우리 테스트로 핀처럼 박아 둔다.
 *
 * 문서를 읽는 대신, "정말 이렇게 동작하나?" 를 테스트로 직접 확인한다.
 * 라이브러리가 업그레이드돼 동작이 바뀌면 이 테스트가 먼저 빨개져 알려 준다.
 */
class BigDecimalLearningTest {

    @DisplayName("equals 는 스케일까지 본다 — 1.0 과 1.00 은 같지 않다")
    @Test
    void equalsConsidersScale() {
        assertFalse(new BigDecimal("1.0").equals(new BigDecimal("1.00")));
    }

    @DisplayName("compareTo 는 값만 본다 — 1.0 과 1.00 은 0(같음)이다")
    @Test
    void compareToIgnoresScale() {
        assertEquals(0, new BigDecimal("1.0").compareTo(new BigDecimal("1.00")));
    }

    @DisplayName("무한소수 나눗셈은 RoundingMode 없이 하면 ArithmeticException 이 난다")
    @Test
    void divideWithoutRoundingThrows() {
        BigDecimal one = new BigDecimal("1");
        BigDecimal three = new BigDecimal("3");
        assertThrows(ArithmeticException.class, () -> one.divide(three));
    }

    @DisplayName("RoundingMode 를 주면 무한소수 나눗셈도 안전하게 동작한다")
    @Test
    void divideWithRoundingWorks() {
        BigDecimal one = new BigDecimal("1");
        BigDecimal three = new BigDecimal("3");
        assertEquals(new BigDecimal("0.33"),
                one.divide(three, 2, RoundingMode.HALF_UP));
    }
}
