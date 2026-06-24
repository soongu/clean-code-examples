package cleancode.patterns.structural.facade.exercise;

/**
 * 서브시스템 ② 계정 생성. 이메일과 비밀번호로 계정을 만든다.
 *
 * 마지막으로 어떤 이메일·비밀번호로 만들었는지 기록해, 퍼사드가 올바른 인자로 부르는지 확인한다.
 */
public class AccountCreator {

    private String lastEmail;
    private String lastPassword;

    public void create(String email, String password) {
        this.lastEmail = email;
        this.lastPassword = password;
    }

    public String getLastEmail() {
        return lastEmail;
    }

    public String getLastPassword() {
        return lastPassword;
    }
}
