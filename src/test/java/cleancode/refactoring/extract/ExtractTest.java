package cleancode.refactoring.extract;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

/**
 * Step 5 — 함수 추출·설명 변수·이름 바꾸기.
 * 같은 테스트가 Before(긴 함수)와 After(추출본) 양쪽에서 통과하면, 구조만 바뀌고 행동은 그대로라는 증거다.
 */
class ExtractTest {

    private final ReceiptBefore before = new ReceiptBefore();
    private final Receipt after = new Receipt();

    @DisplayName("VIP 주문: 추출 전후가 똑같은 영수증을 만든다")
    @Test
    void vipReceiptIsPreserved() {
        String expected = "합계 25000 / 할인 2500 / 배송비 3000 / 최종 25500";
        assertEquals(expected, before.print(new int[] {10000, 15000}, true));
        assertEquals(expected, after.print(new int[] {10000, 15000}, true));
    }

    @DisplayName("무료 배송 구간(3만원 이상): 추출 전후가 일치한다")
    @Test
    void freeShippingIsPreserved() {
        assertEquals(before.print(new int[] {20000, 20000}, false),
            after.print(new int[] {20000, 20000}, false));
    }

    @DisplayName("빈 주문: 경계값에서도 추출 전후가 일치한다")
    @Test
    void emptyOrderIsPreserved() {
        assertEquals(before.print(new int[] {}, false),
            after.print(new int[] {}, false));
    }
}
