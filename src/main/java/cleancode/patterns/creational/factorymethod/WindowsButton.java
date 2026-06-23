package cleancode.patterns.creational.factorymethod;

public class WindowsButton implements Button {

    @Override
    public String draw() {
        return "[윈도우 버튼]";
    }
}
