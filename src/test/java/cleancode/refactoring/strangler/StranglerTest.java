package cleancode.refactoring.strangler;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

/**
 * Step 3 — Strangler Fig. 라우터가 트래픽을 한 갈래씩 새 구현으로 옮겨도 동작이 보존됨을 증명한다.
 */
class StranglerTest {

    private final ShippingFee legacy = new LegacyShippingFee();
    private final ShippingFee modern = new NewShippingFee();
    private final ShippingFee router = new ShippingFeeRouter(legacy, modern);

    @DisplayName("이전 완료된 국내 배송: 새 구현 결과가 낡은 구현과 같아 라우터가 새 구현을 써도 안전하다")
    @Test
    void domesticIsMigratedSafely() {
        Parcel parcel = new Parcel(1500, true);

        assertEquals(5000, legacy.calculate(parcel));
        assertEquals(5000, modern.calculate(parcel));
        assertEquals(5000, router.calculate(parcel));
    }

    @DisplayName("아직 이전 전인 국제 배송: 라우터가 낡은 구현으로 그대로 흘려보낸다")
    @Test
    void internationalStaysOnLegacy() {
        Parcel parcel = new Parcel(1500, false);

        assertEquals(10000, legacy.calculate(parcel));
        assertEquals(router.calculate(parcel), legacy.calculate(parcel));
    }

    @DisplayName("가벼운 국내 배송도 새 구현과 낡은 구현 결과가 일치한다")
    @Test
    void lightDomesticMatches() {
        Parcel parcel = new Parcel(500, true);

        assertEquals(3000, legacy.calculate(parcel));
        assertEquals(legacy.calculate(parcel), modern.calculate(parcel));
    }
}
