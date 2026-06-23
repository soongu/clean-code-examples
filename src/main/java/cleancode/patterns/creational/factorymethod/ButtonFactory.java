package cleancode.patterns.creational.factorymethod;

/**
 * [기초 과제] After — 생성을 이 한곳으로 모은다. 새 OS 는 여기 한 줄만 추가한다.
 */
public class ButtonFactory {

    public Button create(String os) {
        return switch (os) {
            case "WINDOWS" -> new WindowsButton();
            case "MAC" -> new MacButton();
            case "LINUX" -> new LinuxButton();
            default -> throw new IllegalArgumentException("알 수 없는 OS: " + os);
        };
    }
}
