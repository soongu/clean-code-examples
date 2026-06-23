package cleancode.solid.cohesion;

/**
 * [기초 과제 After] 이메일 검증만 담당하는 높은 응집 클래스.
 */
public class EmailValidator {

    private final String email;

    public EmailValidator(String email) {
        this.email = email;
    }

    public boolean isValid() {
        return email.contains("@");
    }
}
