package cleancode.patterns.structural.facade.exercise;

/**
 * Before — 가입 화면이 세 서브시스템의 호출 순서와 조율을 직접 짊어진다.
 *
 * 중복 확인 → 계정 생성 → 환영 메일이라는 절차가 화면 코드 한가운데에 노출되어 있다.
 * 가입을 거는 화면이 여럿이면 이 절차가 곳곳에 복제되고, 순서가 바뀌면 모든 곳을 고쳐야 한다.
 */
public class SignUpScreenBefore {

    private final DuplicateChecker duplicateChecker;
    private final AccountCreator accountCreator;
    private final WelcomeMailer welcomeMailer;

    public SignUpScreenBefore(DuplicateChecker duplicateChecker, AccountCreator accountCreator,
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
