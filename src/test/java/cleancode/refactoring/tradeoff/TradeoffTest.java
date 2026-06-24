package cleancode.refactoring.tradeoff;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

/**
 * Step 8 — 성능 vs 가독성. 두 모습은 '읽기 쉬움'만 다를 뿐, 결과는 완전히 같다.
 *
 * 그래서 선택은 "무엇이 맞나"가 아니라 "이 맥락에서 무엇을 택하나"의 판단 문제가 된다.
 */
class TradeoffTest {

    private final ReadableSum readable = new ReadableSum();
    private final InlinedSum inlined = new InlinedSum();

    @DisplayName("가독성 버전과 성능 버전은 같은 입력에 같은 결과를 낸다")
    @Test
    void bothProduceSameResult() {
        int[] numbers = {1, 2, 3, 4, 5, 6};

        assertEquals(56, readable.sumOfEvenSquares(numbers));
        assertEquals(readable.sumOfEvenSquares(numbers), inlined.sumOfEvenSquares(numbers));
    }

    @DisplayName("빈 배열·홀수만 있는 배열에서도 두 버전 결과가 일치한다")
    @Test
    void edgeCasesMatch() {
        assertEquals(0, readable.sumOfEvenSquares(new int[] {}));
        assertEquals(0, inlined.sumOfEvenSquares(new int[] {}));

        int[] oddsOnly = {1, 3, 5, 7};
        assertEquals(inlined.sumOfEvenSquares(oddsOnly), readable.sumOfEvenSquares(oddsOnly));
    }
}
