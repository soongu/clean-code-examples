package cleancode.patterns.structural.facade.exercise;

/**
 * 퍼사드. 세 서브시스템을 묶어 "회원가입" 창구 하나로 단순화한다.
 *
 * 호출부는 이제 signUp() 한 번만 부르면 된다. 중복 확인 → 계정 생성 → 환영 메일이라는 절차는
 * 이 안에 숨고, 순서가 바뀌어도 호출부는 그대로다.
 */
public class SignUpFacade {

    private final DuplicateChecker duplicateChecker;
    private final AccountCreator accountCreator;
    private final WelcomeMailer welcomeMailer;

    public SignUpFacade(DuplicateChecker duplicateChecker, AccountCreator accountCreator,
            WelcomeMailer welcomeMailer) {
        this.duplicateChecker = duplicateChecker;
        this.accountCreator = accountCreator;
        this.welcomeMailer = welcomeMailer;
    }

    public void signUp(String email, String password) {
        if (duplicateChecker.isDuplicate(email)) {
            throw new IllegalStateException("이미 가입된 이메일입니다");
        }
        accountCreator.create(email, password);
        welcomeMailer.send(email);
    }
}
