package cleancode.solid.cohesion;

/**
 * [기초 과제 Before] 낮은 응집 — 알림 본문과 이메일 검증이 한 클래스에 섞여 있다.
 *
 * formatBody() 는 message 만, isValidEmail() 은 userEmail 만 만진다.
 * 두 메서드가 함께 쓰는 필드가 없다 → 쪼개라는 신호.
 */
public class NotificationManager {

    private final String message;
    private final String userEmail;

    public NotificationManager(String message, String userEmail) {
        this.message = message;
        this.userEmail = userEmail;
    }

    public String formatBody() {
        return "안녕하세요. " + message;
    }

    public boolean isValidEmail() {
        return userEmail.contains("@");
    }
}
