package cleancode.solid.ocp;

/**
 * Before — 수정에 열려 있다(OCP 위반).
 *
 * 새 등급(PLATINUM 등)이 생길 때마다 이 메서드의 if-else 사슬을 또 고쳐야 한다.
 * 이미 잘 돌던 GOLD·SILVER 분기까지 같은 메서드 안에서 함께 위태로워진다.
 */
public class DiscountCalculatorBefore {

    public int discountedPrice(String grade, int price) {
        if (grade.equals("GOLD")) {
            return price - price * 20 / 100;
        } else if (grade.equals("SILVER")) {
            return price - price * 10 / 100;
        } else if (grade.equals("BRONZE")) {
            return price - price * 5 / 100;
        }
        return price;
    }
}
