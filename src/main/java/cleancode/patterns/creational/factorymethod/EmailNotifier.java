package cleancode.patterns.creational.factorymethod;

public class EmailNotifier implements Notifier {

    @Override
    public String send(String message) {
        return "[이메일] " + message;
    }
}
