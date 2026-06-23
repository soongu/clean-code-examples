package cleancode.solid.coupling;

/**
 * 이메일로 알림을 보내는 구체 클래스.
 *
 * After 의 Notifier 인터페이스를 구현하므로, 약결합 쪽에서도 그대로 쓸 수 있다.
 */
public class EmailNotifier implements Notifier {

    @Override
    public String send(String item) {
        return "[EMAIL] " + item + " 주문이 접수되었습니다";
    }
}
