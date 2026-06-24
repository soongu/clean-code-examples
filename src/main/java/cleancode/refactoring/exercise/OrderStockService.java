package cleancode.refactoring.exercise;

/**
 * [응용] 코어(도메인) — 재고를 확인하고 주문을 처리한다.
 *
 * 알림은 AlertPort 약속에만 의존한다. 알림이 '어떻게' 가는지 전혀 모르기 때문에, 외부 푸시 서비스
 * 없이도 가짜 어댑터를 끼워 "성공하면 알림 한 번, 재고 부족이면 알림 없음"을 검증할 수 있다.
 */
public class OrderStockService {

    private final AlertPort alertPort;
    private int stock;

    public OrderStockService(AlertPort alertPort, int initialStock) {
        this.alertPort = alertPort;
        this.stock = initialStock;
    }

    public String placeOrder(int quantity) {
        if (quantity > stock) {
            return "재고 부족";
        }
        stock = stock - quantity;
        alertPort.alert("주문 완료: " + quantity + "개");
        return "주문 완료";
    }
}
