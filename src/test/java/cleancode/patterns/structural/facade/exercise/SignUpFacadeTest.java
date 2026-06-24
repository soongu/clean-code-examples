package cleancode.patterns.structural.facade.exercise;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class SignUpFacadeTest {

    @DisplayName("정상 가입: 퍼사드가 계정 생성·환영 메일을 올바른 인자로 부른다")
    @Test
    void facadeCreatesAccountAndSendsMail() {
        AccountCreator accountCreator = new AccountCreator();
        WelcomeMailer welcomeMailer = new WelcomeMailer();
        SignUpFacade facade = new SignUpFacade(
                new DuplicateChecker(), accountCreator, welcomeMailer);

        facade.signUp("new@example.com", "pw1234");

        assertEquals("new@example.com", accountCreator.getLastEmail());
        assertEquals("pw1234", accountCreator.getLastPassword());
        assertEquals("new@example.com", welcomeMailer.getLastEmail());
    }

    @DisplayName("중복 이메일: 예외를 던지고 계정 생성·메일 발송으로 진행하지 않는다")
    @Test
    void facadeRejectsDuplicateEmail() {
        AccountCreator accountCreator = new AccountCreator();
        WelcomeMailer welcomeMailer = new WelcomeMailer();
        SignUpFacade facade = new SignUpFacade(
                new DuplicateChecker(), accountCreator, welcomeMailer);

        assertThrows(IllegalStateException.class,
                () -> facade.signUp("dup@example.com", "pw1234"));

        assertNull(accountCreator.getLastEmail());
        assertNull(welcomeMailer.getLastEmail());
    }

    @DisplayName("행동 보존: 절차를 직접 짊어진 Before 와 퍼사드 After 가 같게 동작한다")
    @Test
    void facadeMatchesBefore() {
        AccountCreator beforeAccount = new AccountCreator();
        WelcomeMailer beforeMailer = new WelcomeMailer();
        SignUpScreenBefore before = new SignUpScreenBefore(
                new DuplicateChecker(), beforeAccount, beforeMailer);

        AccountCreator afterAccount = new AccountCreator();
        WelcomeMailer afterMailer = new WelcomeMailer();
        SignUpFacade after = new SignUpFacade(
                new DuplicateChecker(), afterAccount, afterMailer);

        before.signUp("new@example.com", "pw1234");
        after.signUp("new@example.com", "pw1234");

        assertEquals(beforeAccount.getLastEmail(), afterAccount.getLastEmail());
        assertEquals(beforeAccount.getLastPassword(), afterAccount.getLastPassword());
        assertEquals(beforeMailer.getLastEmail(), afterMailer.getLastEmail());
    }
}
