package cleancode.refactoring.characterization;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

/**
 * 특성화 테스트(Characterization Test).
 *
 * 이 테스트는 "이 값이 옳은가?"를 묻지 않는다. "지금 이 코드가 실제로 무슨 값을 내는가?"를 그대로 박제한다.
 * 그래서 단언 값(200·1200·50000)은 우리가 바라는 정답이 아니라, 레거시가 현재 내놓는 값을 받아 적은 것이다.
 * 이 그물을 쳐 둔 뒤에야 리팩토링이 행동을 바꾸지 않았는지 매번 확인할 수 있다.
 */
class LegacyPointPolicyCharacterizationTest {

    private final LegacyPointPolicy policy = new LegacyPointPolicy();

    @DisplayName("일반 등급은 100원당 1점을 적립한다 — 현재 동작을 그대로 고정")
    @Test
    void regularEarnsBaseRate() {
        assertEquals(100, policy.earn(10000, "REGULAR", false));
        assertEquals(100, policy.earn(10000, null, false));
    }

    @DisplayName("VIP는 2배, VVIP는 3배 — 등급 분기의 현재 동작을 고정")
    @Test
    void gradeMultiplies() {
        assertEquals(200, policy.earn(10000, "VIP", false));
        assertEquals(300, policy.earn(10000, "VVIP", false));
    }

    @DisplayName("첫 구매 보너스 1000점은 등급 배수가 적용된 뒤 더해진다")
    @Test
    void firstPurchaseBonusAddedAfterMultiplier() {
        assertEquals(1200, policy.earn(10000, "VIP", true));
    }

    @DisplayName("적립 상한 50000점에서 잘린다 — 이 한도도 현재 동작이라 고정한다")
    @Test
    void cappedAtUpperLimit() {
        assertEquals(50000, policy.earn(3_000_000, "VVIP", false));
    }
}
