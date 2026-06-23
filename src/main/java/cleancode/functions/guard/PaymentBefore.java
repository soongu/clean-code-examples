package cleancode.functions.guard;

public class PaymentBefore {

    public String pay(Order order) {
        if (order == null) {
            return "주문 없음";
        } else {
            if (order.items() > 0) {
                if (order.balance() >= order.amount()) {
                    return "결제 완료";
                } else {
                    return "잔액 부족";
                }
            } else {
                return "빈 주문";
            }
        }
    }
}
