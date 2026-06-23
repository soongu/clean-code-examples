package cleancode.patterns.creational.factorymethod;

/**
 * [기초 과제] Before — OS → new 분기가 메서드 안에 들어 있다.
 */
public class ButtonRendererBefore {

    public String render(String os) {
        if (os.equals("WINDOWS")) {
            return new WindowsButton().draw();
        } else if (os.equals("MAC")) {
            return new MacButton().draw();
        } else {
            throw new IllegalArgumentException("알 수 없는 OS: " + os);
        }
    }
}
