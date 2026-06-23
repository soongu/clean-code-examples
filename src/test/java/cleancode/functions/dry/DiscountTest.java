package cleancode.functions.dry;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

class DiscountTest {

    @DisplayName("중복 계산을 한 함수로 묶어도 세 할인 정책의 가격은 그대로다")
    @ParameterizedTest(name = "{0}원")
    @ValueSource(ints = {0, 1000, 9999, 10000, 33333})
    void extractingCommonFormulaPreservesPrices(int price) {
        DiscountBefore before = new DiscountBefore();
        DiscountAfter after = new DiscountAfter();

        assertEquals(before.loyalPrice(price), after.loyalPrice(price));
        assertEquals(before.repeatPrice(price), after.repeatPrice(price));
        assertEquals(before.eventPrice(price), after.eventPrice(price));
    }
}
