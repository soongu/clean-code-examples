package cleancode.comments.misleading;

public class StaleCommentBefore {

    // 무료배송 기준: 3만원 이상 구매 시
    public boolean isFreeShipping(int totalPrice) {
        return totalPrice >= 50_000;
    }
}
