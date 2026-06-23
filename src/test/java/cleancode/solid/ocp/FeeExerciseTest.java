package cleancode.solid.ocp;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class FeeExerciseTest {

    private final FeeCalculatorBefore before = new FeeCalculatorBefore();
    private final FeeCalculatorAfter after = new FeeCalculatorAfter();

    @DisplayName("[응용 과제] 카드·계좌 수수료가 Before 와 After 에서 같다")
    @Test
    void existingMethodsMatch() {
        assertEquals(before.fee("CARD", 10_000), after.fee(new CardFee(), 10_000));
        assertEquals(before.fee("BANK", 10_000), after.fee(new BankFee(), 10_000));
    }

    @DisplayName("[응용 과제] 새 수단 KAKAO 는 기존 코드 수정 없이 클래스 추가만으로 동작한다")
    @Test
    void newMethodNeedsNoExistingChange() {
        assertEquals(200, after.fee(new KakaoFee(), 10_000));
    }
}
