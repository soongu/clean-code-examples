package cleancode.refactoring.legacy;

/**
 * 알림을 보내는 약속(이음새).
 *
 * 코어 로직은 "메시지를 보낸다"만 알면 되고, 그게 이메일인지 SMS 인지 테스트용 가짜인지는 모른다.
 * 이 인터페이스가 바로 '이음새(seam)' — 코드를 고치지 않고 동작(보내는 방식)을 갈아 끼우는 지점이다.
 */
public interface Notifier {

    void send(String message);
}
