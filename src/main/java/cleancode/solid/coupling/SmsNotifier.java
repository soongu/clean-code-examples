package cleancode.solid.coupling;

/**
 * SMS 로 알림을 보내는 또 다른 구현.
 *
 * 약결합 쪽(OrderServiceAfter)은 이걸 끼워 넣어도 코드를 한 줄도 안 고친다.
 * 강결합 쪽(OrderServiceBefore)은 이 클래스로 바꾸려면 본문을 직접 수정해야 한다.
 */
public class SmsNotifier implements Notifier {

    @Override
    public String send(String item) {
        return "[SMS] " + item + " 주문이 접수되었습니다";
    }
}
