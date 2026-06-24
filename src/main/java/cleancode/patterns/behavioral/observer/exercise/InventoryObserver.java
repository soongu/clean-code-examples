package cleancode.patterns.behavioral.observer.exercise;

/**
 * 과제 [응용] After — 재고 차감 후처리 구독자.
 */
public class InventoryObserver implements OrderObserver {

    private String lastHandled = "";

    @Override
    public void onCompleted(String orderId) {
        this.lastHandled = orderId + " 재고 차감";
    }

    public String getLastHandled() {
        return lastHandled;
    }
}
