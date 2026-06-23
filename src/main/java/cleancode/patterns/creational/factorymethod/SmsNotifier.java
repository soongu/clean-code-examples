package cleancode.patterns.creational.factorymethod;

public class SmsNotifier implements Notifier {

    @Override
    public String send(String message) {
        return "[문자] " + message;
    }
}
