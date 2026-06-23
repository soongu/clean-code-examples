package cleancode.patterns.creational.factorymethod;

/**
 * After — "채널 → 알림 객체" 생성 로직을 이 한 곳에 모은다(간단한 팩토리).
 *
 * 호출부는 더 이상 new 를 모른다. 새 채널을 추가할 때 고칠 곳은 이 팩토리 하나뿐 —
 * 호출부는 한 줄도 바뀌지 않는다. B-1 의 OCP(확장에는 열고 수정에는 닫는다)를
 * 생성 영역에서 실현한 모습이다.
 */
public class NotifierFactory {

    public Notifier create(String channel) {
        return switch (channel) {
            case "EMAIL" -> new EmailNotifier();
            case "SMS" -> new SmsNotifier();
            case "PUSH" -> new PushNotifier();
            default -> throw new IllegalArgumentException("알 수 없는 채널: " + channel);
        };
    }
}
