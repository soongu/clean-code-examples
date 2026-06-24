package cleancode.patterns.behavioral.observer.exercise;

import java.util.ArrayList;
import java.util.List;

/**
 * 과제 [응용] After — 발행자. 구독자 목록에 대고 "완료됐다"고 알리기만 한다.
 *
 * 누가 무엇을 후처리하는지 모른다. 쿠폰 발급 같은 후처리가 늘어도 subscribe 로 끼우면 그만이라,
 * 이 클래스는 한 줄도 바뀌지 않는다.
 */
public class OrderService {

    private final List<OrderObserver> observers = new ArrayList<>();

    public void subscribe(OrderObserver observer) {
        observers.add(observer);
    }

    public void complete(String orderId) {
        // 주문을 완료 처리하고, 구독자들에게 알리기만 한다
        for (OrderObserver observer : observers) {
            observer.onCompleted(orderId);
        }
    }
}
