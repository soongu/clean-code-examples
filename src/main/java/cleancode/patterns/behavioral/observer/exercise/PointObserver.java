package cleancode.patterns.behavioral.observer.exercise;

/**
 * 과제 [응용] After — 포인트 적립 후처리 구독자.
 */
public class PointObserver implements OrderObserver {

    private String lastHandled = "";

    @Override
    public void onCompleted(String orderId) {
        this.lastHandled = orderId + " 포인트 적립";
    }

    public String getLastHandled() {
        return lastHandled;
    }
}
