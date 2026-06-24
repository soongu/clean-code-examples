package cleancode.refactoring.smells;

/**
 * 코드 스멜 — 긴 함수(Long Method).
 *
 * checkout 한 메서드가 합계·등급 할인·배송비·영수증 문자열 조립까지 한 호흡에 다 한다.
 * 줄 수가 길다는 것 자체보다, '한 가지 일'이 아니라 여러 일이 섞여 추상화 수준이 들쭉날쭉한 게 문제다.
 * 어디까지가 '합계'이고 어디부터가 '문자열 조립'인지 눈으로 잘라 가며 읽어야 한다.
 */
public class LongMethod {

    public String checkout(int[] prices, String grade) {
        int subtotal = 0;
        for (int price : prices) {
            subtotal += price;
        }

        int discount = 0;
        if (grade.equals("VIP")) {
            discount = subtotal / 10;
        }
        int discounted = subtotal - discount;

        int shipping = discounted >= 30000 ? 0 : 3000;
        int total = discounted + shipping;

        return "합계 " + subtotal + "원, 할인 " + discount
            + "원, 배송비 " + shipping + "원, 최종 " + total + "원";
    }
}
