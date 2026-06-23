package cleancode.functions.sideeffect;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class SideEffectTest {

    @DisplayName("Before 의 checkPassword 는 비밀번호가 맞으면 몰래 세션까지 초기화한다")
    @Test
    void beforeHasHiddenSideEffect() {
        SideEffectBefore before = new SideEffectBefore();

        boolean valid = before.checkPassword("1234", "1234");

        assertTrue(valid);
        assertTrue(before.isSessionInitialized());
    }

    @DisplayName("After 는 검증과 세션 초기화가 분리돼 호출만으론 세션이 바뀌지 않는다")
    @Test
    void afterSeparatesPureCheckFromSideEffect() {
        SideEffectAfter after = new SideEffectAfter();

        boolean valid = after.isPasswordValid("1234", "1234");

        assertTrue(valid);
        assertFalse(after.isSessionInitialized());
    }

    @DisplayName("호출부가 검증과 세션 초기화를 명시적으로 조립하면 Before 와 최종 상태가 같다")
    @Test
    void callerComposesSameFinalStateAsBefore() {
        SideEffectBefore before = new SideEffectBefore();
        before.checkPassword("1234", "1234");

        SideEffectAfter after = new SideEffectAfter();
        if (after.isPasswordValid("1234", "1234")) {
            after.initializeSession();
        }

        assertEquals(before.isSessionInitialized(), after.isSessionInitialized());
        assertTrue(after.isSessionInitialized());
    }
}
