package cleancode.refactoring.conditional;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

/**
 * Step 6 — 조건문 분해와 매개변수 객체.
 * 두 리팩토링 모두 같은 테스트가 Before·After 양쪽에서 통과하는 것으로 행동 보존을 증명한다.
 */
class ConditionalTest {

    @DisplayName("조건문 분해: 성수기 할증·평시 할인이 분해 전후로 같은 요금을 낸다")
    @Test
    void holidayFeeIsPreserved() {
        HolidayFeeBefore before = new HolidayFeeBefore();
        HolidayFee after = new HolidayFee();

        assertEquals(13000, before.fee(10000, true, false));
        assertEquals(13000, after.fee(10000, true, false));

        assertEquals(9500, before.fee(10000, false, false));
        assertEquals(9500, after.fee(10000, false, false));

        assertEquals(before.fee(10000, false, true), after.fee(10000, false, true));
    }

    @DisplayName("매개변수 객체: 세 인자를 Shipment 로 묶어도 배송비는 그대로다")
    @Test
    void shipmentCostIsPreserved() {
        ShipmentCostBefore before = new ShipmentCostBefore();
        ShipmentCost after = new ShipmentCost();

        assertEquals(3100, before.cost(3, 2500, 10));
        assertEquals(3100, after.cost(new Shipment(3, 2500, 10)));
    }
}
