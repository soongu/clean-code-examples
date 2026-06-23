package cleancode.solid.coupling;

/**
 * After — 약결합(loose coupling).
 *
 * 구체 클래스 대신 Notifier 라는 "약속"에만 기댄다.
 * 무엇을 끼울지는 바깥에서 정해 넘겨준다(생성자로 주입).
 * - 이메일이든 SMS 든, 새 수단을 넣어도 이 클래스는 한 줄도 안 바뀐다.
 * - 테스트에서 원하는 구현을 끼워 넣을 수 있다.
 *
 * (여기서는 "느슨하게 잇기"까지만 본다. 이 인터페이스 의존을 한 단계 더 끌어올린
 *  의존성 역전(DIP)은 다음 모듈에서 정식으로 다룬다.)
 */
public class OrderServiceAfter {

    private final Notifier notifier;

    public OrderServiceAfter(Notifier notifier) {
        this.notifier = notifier;
    }

    public String placeOrder(String item) {
        return notifier.send(item);
    }
}
