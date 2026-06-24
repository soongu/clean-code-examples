package cleancode.refactoring.extract;

/**
 * After — 한 가지 일씩 작은 함수로 추출하고, 의도를 드러내는 이름과 설명 변수를 둔다.
 *
 * print 는 이제 '무엇을 하는지'의 차례만 읽힌다 — 합계 → 할인 → 배송비 → 최종. '어떻게'는 각 함수가 안다.
 * 매직 넘버 30000·3000·10 은 이름 붙은 상수가 됐다(A-1 이름·A-2 함수 추출이 돌아온 자리).
 */
public class Receipt {

    private static final int FREE_SHIPPING_THRESHOLD = 30000;
    private static final int SHIPPING_FEE = 3000;
    private static final int VIP_DISCOUNT_DIVISOR = 10;

    public String print(int[] prices, boolean isVip) {
        int subtotal = subtotal(prices);
        int discount = discountFor(subtotal, isVip);
        int discountedTotal = subtotal - discount;
        int shippingFee = shippingFeeFor(discountedTotal);
        int finalTotal = discountedTotal + shippingFee;
        return "합계 " + subtotal + " / 할인 " + discount
            + " / 배송비 " + shippingFee + " / 최종 " + finalTotal;
    }

    private int subtotal(int[] prices) {
        int subtotal = 0;
        for (int price : prices) {
            subtotal += price;
        }
        return subtotal;
    }

    private int discountFor(int subtotal, boolean isVip) {
        return isVip ? subtotal / VIP_DISCOUNT_DIVISOR : 0;
    }

    private int shippingFeeFor(int discountedTotal) {
        boolean qualifiesForFreeShipping = discountedTotal >= FREE_SHIPPING_THRESHOLD;
        return qualifiesForFreeShipping ? 0 : SHIPPING_FEE;
    }
}
