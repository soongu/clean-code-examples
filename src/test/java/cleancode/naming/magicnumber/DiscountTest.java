package cleancode.naming.magicnumber;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

class DiscountTest {

    @DisplayName("매직 넘버를 상수로 바꿔도 최종 가격은 모든 구매 구간에서 동일하다")
    @ParameterizedTest(name = "{0}원 · 구매 {1}회")
    @CsvSource({
            "10000, 0",
            "10000, 2",
            "10000, 3",
            "10000, 9",
            "10000, 10",
            "10000, 25"
    })
    void extractingConstantsPreservesBehavior(int price, int purchaseCount) {
        int before = new DiscountBefore().finalPrice(price, purchaseCount);
        int after = new DiscountAfter().finalPrice(price, purchaseCount);

        assertEquals(before, after);
    }
}
