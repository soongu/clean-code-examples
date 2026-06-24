package cleancode.refactoring.extract;

/**
 * Before — 영수증 한 줄을 만드는 긴 함수. 합계·할인·배송비·문자열 조립이 한 덩어리로 엉켜 있다.
 *
 * 변수 이름도 sum·d·ship 처럼 짧아 의도가 안 보이고, 조건식 30000 의 뜻도 코드에 안 적혀 있다.
 */
public class ReceiptBefore {

    public String print(int[] prices, boolean isVip) {
        int sum = 0;
        for (int p : prices) {
            sum += p;
        }
        int d = isVip ? sum / 10 : 0;
        int afterDiscount = sum - d;
        int ship = afterDiscount >= 30000 ? 0 : 3000;
        return "합계 " + sum + " / 할인 " + d + " / 배송비 " + ship + " / 최종 " + (afterDiscount + ship);
    }
}
