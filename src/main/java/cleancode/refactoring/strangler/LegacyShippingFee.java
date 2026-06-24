package cleancode.refactoring.strangler;

/**
 * 낡은 배송비 계산기. 오래된 코드라 손대기 무섭지만, 지금도 모든 배송비를 책임지고 있다.
 *
 * 기본요금(국내 3000·국제 8000)에 1kg 초과면 2000 을 더한다.
 */
public class LegacyShippingFee implements ShippingFee {

    @Override
    public int calculate(Parcel parcel) {
        int base = parcel.domestic() ? 3000 : 8000;
        if (parcel.weightGrams() > 1000) {
            base = base + 2000;
        }
        return base;
    }
}
