package cleancode.patterns.structural.facade.exercise;

/**
 * 서브시스템 ③ 환영 메일. 가입한 이메일로 환영 메일을 보낸다.
 *
 * 마지막으로 어디로 보냈는지 기록해, 퍼사드가 계정 생성 다음에 이 서비스를 부르는지 확인한다.
 */
public class WelcomeMailer {

    private String lastEmail;

    public void send(String email) {
        this.lastEmail = email;
    }

    public String getLastEmail() {
        return lastEmail;
    }
}
