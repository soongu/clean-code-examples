package cleancode.patterns.creational.factorymethod;

/**
 * Before — 어떤 알림 객체를 만들지 정하는 if/new 가 호출부 한가운데에 박혀 있다.
 *
 * 문제는 이 "채널 → new" 분기가 알림이 필요한 곳마다 복사돼 흩어진다는 것이다.
 * 새 채널(예: 카카오톡)을 추가하면 흩어진 분기를 전부 찾아 고쳐야 한다 —
 * 한 곳을 놓치면 그 자리만 새 채널을 모른다.
 */
public class NotificationServiceBefore {

    public String notify(String channel, String message) {
        Notifier notifier;
        if (channel.equals("EMAIL")) {
            notifier = new EmailNotifier();
        } else if (channel.equals("SMS")) {
            notifier = new SmsNotifier();
        } else if (channel.equals("PUSH")) {
            notifier = new PushNotifier();
        } else {
            throw new IllegalArgumentException("알 수 없는 채널: " + channel);
        }
        return notifier.send(message);
    }
}
