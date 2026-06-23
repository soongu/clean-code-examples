package cleancode.patterns.creational.factorymethod;

/**
 * 알림을 보내는 약속(추상). 채널마다 보내는 방식이 다르지만, 호출부는 "보낸다"만 안다.
 */
public interface Notifier {

    String send(String message);
}
