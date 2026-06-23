package cleancode.patterns.creational.factorymethod;

/**
 * [기초 과제] After — 팩토리를 주입받아 new 를 모른다. 호출부는 OS 가 늘어도 안 바뀐다.
 */
public class ButtonRendererAfter {

    private final ButtonFactory factory;

    public ButtonRendererAfter(ButtonFactory factory) {
        this.factory = factory;
    }

    public String render(String os) {
        return factory.create(os).draw();
    }
}
