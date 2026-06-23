package cleancode.patterns.creational.factorymethod;

/**
 * After — 생성을 팩토리에 맡기고, 서비스는 "보낸다"는 본래 일에만 집중한다.
 *
 * 팩토리를 생성자로 주입받으니(B-2 의 DI), 어떤 알림을 만들지 결정하는 책임이
 * 서비스 밖으로 빠졌다. 서비스 코드에는 new 가 한 번도 등장하지 않는다.
 */
public class NotificationServiceAfter {

    private final NotifierFactory factory;

    public NotificationServiceAfter(NotifierFactory factory) {
        this.factory = factory;
    }

    public String notify(String channel, String message) {
        return factory.create(channel).send(message);
    }
}
