package cleancode.patterns.behavioral.state;

/**
 * Before — 상태를 문자열로 들고, 메서드마다 같은 상태 분기를 되풀이한다.
 *
 * ship·deliver·cancel 세 메서드가 저마다 PAID·SHIPPED·DELIVERED·CANCELLED 를 다시
 * 따진다. 상태가 하나 늘면 세 메서드를 모두 열어 분기를 더해야 하고, "이 상태에서 뭘 할 수
 * 있나"가 코드 곳곳에 흩어진다. 코드 리뷰에서 "상태마다 같은 조건문이 중복돼요"라고 듣는 모습이다.
 */
public class OrderBefore {

    private String status = "PAID";

    public void ship() {
        if (status.equals("PAID")) {
            status = "SHIPPED";
        } else if (status.equals("SHIPPED")) {
            throw new IllegalStateException("이미 배송 중입니다");
        } else if (status.equals("DELIVERED")) {
            throw new IllegalStateException("이미 배송 완료된 주문입니다");
        } else {
            throw new IllegalStateException("취소된 주문은 배송할 수 없습니다");
        }
    }

    public void deliver() {
        if (status.equals("SHIPPED")) {
            status = "DELIVERED";
        } else if (status.equals("PAID")) {
            throw new IllegalStateException("아직 배송이 시작되지 않았습니다");
        } else if (status.equals("DELIVERED")) {
            throw new IllegalStateException("이미 배송 완료된 주문입니다");
        } else {
            throw new IllegalStateException("취소된 주문은 배송할 수 없습니다");
        }
    }

    public void cancel() {
        if (status.equals("PAID")) {
            status = "CANCELLED";
        } else if (status.equals("SHIPPED")) {
            throw new IllegalStateException("배송 중인 주문은 취소할 수 없습니다");
        } else if (status.equals("DELIVERED")) {
            throw new IllegalStateException("배송 완료된 주문은 취소할 수 없습니다");
        } else {
            throw new IllegalStateException("이미 취소된 주문입니다");
        }
    }

    public String status() {
        return status;
    }
}
