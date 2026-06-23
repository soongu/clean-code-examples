package cleancode.comments.misleading;

public class StaleCommentAfter {

    private static final int FREE_SHIPPING_THRESHOLD = 50_000;

    public boolean isFreeShipping(int totalPrice) {
        return totalPrice >= FREE_SHIPPING_THRESHOLD;
    }
}
