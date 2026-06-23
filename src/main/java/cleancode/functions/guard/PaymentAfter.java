package cleancode.functions.guard;

public class PaymentAfter {

    public String pay(Order order) {
        if (order == null) {
            return "주문 없음";
        }
        if (order.items() <= 0) {
            return "빈 주문";
        }
        if (order.balance() < order.amount()) {
            return "잔액 부족";
        }
        return "결제 완료";
    }
}
