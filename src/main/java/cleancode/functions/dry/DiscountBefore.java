package cleancode.functions.dry;

public class DiscountBefore {

    public int loyalPrice(int price) {
        return price - (int) (price * 0.2);
    }

    public int repeatPrice(int price) {
        return price - (int) (price * 0.1);
    }

    public int eventPrice(int price) {
        return price - (int) (price * 0.3);
    }
}
