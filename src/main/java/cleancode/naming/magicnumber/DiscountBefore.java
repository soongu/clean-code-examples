package cleancode.naming.magicnumber;

public class DiscountBefore {

    public int finalPrice(int price, int purchaseCount) {
        if (purchaseCount >= 10) {
            return price - (int) (price * 0.2);
        } else if (purchaseCount >= 3) {
            return price - (int) (price * 0.1);
        }
        return price;
    }
}
