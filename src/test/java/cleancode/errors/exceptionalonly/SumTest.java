package cleancode.errors.exceptionalonly;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class SumTest {

    @DisplayName("같은 배열에서 Before(예외 흐름 제어)와 After(경계 검사)의 합계가 같다")
    @Test
    void bothProduceSameSum() {
        int[] numbers = {3, 7, 11, 20};

        ExceptionDrivenSum before = new ExceptionDrivenSum();
        BoundCheckedSum after = new BoundCheckedSum();

        assertEquals(before.sum(numbers), after.sum(numbers));
        assertEquals(41, after.sum(numbers));
    }

    @DisplayName("빈 배열에서도 둘 다 0 을 돌려준다")
    @Test
    void bothHandleEmptyArray() {
        int[] empty = {};

        assertEquals(0, new ExceptionDrivenSum().sum(empty));
        assertEquals(0, new BoundCheckedSum().sum(empty));
    }

    @DisplayName("checked → unchecked 감싸기: 숫자가 아니면 우리 도메인 예외로 던진다")
    @Test
    void configLoaderWrapsLowLevelException() {
        ConfigLoader loader = new ConfigLoader();

        assertEquals(30, loader.loadTimeout("30"));
        assertThrows(ConfigParseException.class, () -> loader.loadTimeout("abc"));
    }

    @DisplayName("감싼 예외는 원래 원인(cause)을 잃지 않는다")
    @Test
    void wrappedExceptionKeepsCause() {
        ConfigLoader loader = new ConfigLoader();

        ConfigParseException thrown = assertThrows(ConfigParseException.class,
                () -> loader.loadTimeout("abc"));
        assertSame(NumberFormatException.class, thrown.getCause().getClass());
    }
}
