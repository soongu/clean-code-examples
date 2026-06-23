package cleancode.solid.cohesion;

/**
 * [기초 과제 After] 알림 본문만 담당하는 높은 응집 클래스.
 */
public class NotificationBody {

    private final String message;

    public NotificationBody(String message) {
        this.message = message;
    }

    public String format() {
        return "안녕하세요. " + message;
    }
}
