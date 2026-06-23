package cleancode.comments.misleading;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class StaleCommentTest {

    @Test
    @DisplayName("주석은 '3만원'이라 적혀 있지만 실제 코드는 5만원 — 주석이 거짓말한다")
    void commentLiesAboutThreshold() {
        StaleCommentBefore sut = new StaleCommentBefore();

        // 주석 말이 맞다면 3만원에서 true여야 하지만, 실제로는 false다.
        assertFalse(sut.isFreeShipping(30_000));
        assertTrue(sut.isFreeShipping(50_000));
    }

    @Test
    @DisplayName("거짓 주석을 걷어내고 상수로 의도를 드러내도 동작은 그대로다")
    void removingMisleadingCommentPreservesBehavior() {
        StaleCommentBefore before = new StaleCommentBefore();
        StaleCommentAfter after = new StaleCommentAfter();

        for (int price : new int[] {0, 30_000, 49_999, 50_000, 80_000}) {
            assertEquals(before.isFreeShipping(price), after.isFreeShipping(price));
        }
    }

    @Test
    @DisplayName("좋은 주석 예시 클래스의 반올림은 정상 동작한다")
    void goodCommentsRoundToWon() {
        assertEquals(1235L, new GoodComments().roundToWon(1234.6));
    }
}
