package cleancode.refactoring.strangler;

/**
 * Strangler Fig — 낡은 구현을 통째로 들어내지 않고, 한 갈래씩 새 구현으로 옮기는 교체용 창구.
 *
 * 호출하는 쪽은 여전히 ShippingFee 하나만 본다. 그 뒤에서 라우터가 결정한다.
 *  · 국내 배송 — 새 구현으로 '이전 완료'(결과가 같음을 확인했다)
 *  · 국제 배송 — 아직 '레거시'. 검증이 끝나면 이 한 줄만 바꿔 새 구현으로 넘긴다.
 * 무화과나무가 숙주를 천천히 감싸 끝내 대체하듯, 트래픽을 한 갈래씩 옮겨 낡은 코드를 말려 죽인다.
 */
public class ShippingFeeRouter implements ShippingFee {

    private final ShippingFee legacy;
    private final ShippingFee modern;

    public ShippingFeeRouter(ShippingFee legacy, ShippingFee modern) {
        this.legacy = legacy;
        this.modern = modern;
    }

    @Override
    public int calculate(Parcel parcel) {
        if (parcel.domestic()) {
            return modern.calculate(parcel);
        }
        return legacy.calculate(parcel);
    }
}
