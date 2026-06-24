package cleancode.patterns.behavioral.observer.exercise;

/**
 * 과제 [응용] Before — 주문 완료 처리가 후처리 대상을 직접 다 안다(강결합).
 */
public class OrderServiceBefore {

    public void complete(String orderId) {
        // 주문을 완료 처리하고...
        // 알려야 할 곳을 직접 다 호출한다
        System.out.println(orderId + " 재고 차감");
        System.out.println(orderId + " 포인트 적립");
        System.out.println(orderId + " 완료 메일 발송");
    }
}
