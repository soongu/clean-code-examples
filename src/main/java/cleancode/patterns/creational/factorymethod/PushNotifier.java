package cleancode.patterns.creational.factorymethod;

public class PushNotifier implements Notifier {

    @Override
    public String send(String message) {
        return "[푸시] " + message;
    }
}
