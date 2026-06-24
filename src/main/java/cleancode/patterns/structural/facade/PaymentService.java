package cleancode.patterns.structural.facade;

/**
 * 서브시스템 ② 결제. 금액을 청구하고 결제 ID 를 돌려준다.
 *
 * 마지막으로 어떤 상품을 얼마에 청구했는지 기록해, 퍼사드가 올바른 인자로 부르는지 확인한다.
 */
public class PaymentService {

    private String lastItemId;
    private int lastAmount;

    public String charge(String itemId, int amount) {
        this.lastItemId = itemId;
        this.lastAmount = amount;
        return "PAY-" + itemId;
    }

    public String getLastItemId() {
        return lastItemId;
    }

    public int getLastAmount() {
        return lastAmount;
    }
}
