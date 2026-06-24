package cleancode.patterns.behavioral.observer.exercise;

/**
 * 과제 [응용] After — 주문 완료 통지를 받는 후처리의 약속.
 */
public interface OrderObserver {

    void onCompleted(String orderId);
}
