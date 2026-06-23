package cleancode.formatting.vertical;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class VerticalFormattingTest {

    @Test
    @DisplayName("포매팅만 정리해도 sum·max 계산 결과는 그대로다")
    void reformattingPreservesBehavior() {
        int[] numbers = {3, 1, 4, 1, 5, 9, 2, 6};

        VerticalFormattingBefore before = new VerticalFormattingBefore();
        VerticalFormattingAfter after = new VerticalFormattingAfter();

        assertEquals(before.sum(numbers), after.sum(numbers));
        assertEquals(before.max(numbers), after.max(numbers));
        assertEquals(31, after.sum(numbers));
        assertEquals(9, after.max(numbers));
    }
}
