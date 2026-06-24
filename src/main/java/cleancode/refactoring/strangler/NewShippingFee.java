package cleancode.refactoring.strangler;

/**
 * 새로 짠 배송비 계산기. 같은 규칙을 더 깨끗하게 표현했고, 결과는 낡은 구현과 한 푼도 다르지 않다.
 *
 * "결과가 같다"가 핵심이다. 그래야 라우터가 이 구현으로 트래픽을 한 건씩 넘겨도 동작이 바뀌지 않는다.
 */
public class NewShippingFee implements ShippingFee {

    private static final int HEAVY_THRESHOLD_GRAMS = 1000;
    private static final int HEAVY_SURCHARGE = 2000;

    @Override
    public int calculate(Parcel parcel) {
        int base = parcel.domestic() ? 3000 : 8000;
        int heavySurcharge = parcel.weightGrams() > HEAVY_THRESHOLD_GRAMS ? HEAVY_SURCHARGE : 0;
        return base + heavySurcharge;
    }
}
