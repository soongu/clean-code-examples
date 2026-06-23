package cleancode.patterns.creational.staticfactory;

/**
 * Before — public 생성자를 그대로 노출한다. 생성자에는 이름이 없다.
 *
 * 호출부는 new AccountBefore("guest@noreply", "GUEST") 처럼 역할 문자열을 매번 손으로 적는다.
 * "GUEST" 가 뭘 뜻하는지, 오타("GEUST")가 났는지, 게스트의 기본 이메일이 뭔지를
 * 호출부 곳곳이 알아야 한다. 생성 세부가 코드 여기저기로 새어 나간다.
 */
public class AccountBefore {

    private final String email;
    private final String role;

    public AccountBefore(String email, String role) {
        this.email = email;
        this.role = role;
    }

    public String email() {
        return email;
    }

    public String role() {
        return role;
    }
}
