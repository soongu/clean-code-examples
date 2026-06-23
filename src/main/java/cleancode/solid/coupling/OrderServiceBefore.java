package cleancode.solid.coupling;

/**
 * Before — 강결합(tight coupling).
 *
 * 구체 클래스 EmailNotifier 를 직접 new 로 만들어 붙들고 있다.
 * - 알림 수단을 SMS 로 바꾸려면 이 클래스의 본문을 고쳐야 한다.
 * - 테스트할 때 진짜 EmailNotifier 가 강제로 끼어든다(가짜로 갈아 끼울 수 없다).
 * 한 곳(알림 수단)이 바뀌면 여기까지 함께 깨진다.
 */
public class OrderServiceBefore {

    private final EmailNotifier notifier = new EmailNotifier();

    public String placeOrder(String item) {
        return notifier.send(item);
    }
}
