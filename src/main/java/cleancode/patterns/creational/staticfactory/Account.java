package cleancode.patterns.creational.staticfactory;

/**
 * After — 생성자를 감추고(private), 이름 있는 정적 팩토리 메서드로만 만들게 한다.
 *
 * Account.guest() / Account.member(email) / Account.admin(email) 은 "무엇을 만드는지"가
 * 이름에 드러난다. 게스트의 기본 이메일이나 역할 문자열 같은 생성 세부는 이 클래스 안에
 * 한 번만 적혀 있어, 호출부는 "GUEST" 같은 문자열을 더 이상 직접 다루지 않는다.
 *
 * 정적 팩토리는 이름을 가질 수 있고(생성자는 못 가진다), 필요하면 캐시한 인스턴스나
 * 하위 타입을 돌려줄 수도 있다 — 생성자가 못 하는 일들이다.
 */
public class Account {

    private static final String GUEST_EMAIL = "guest@noreply";

    private final String email;
    private final String role;

    private Account(String email, String role) {
        this.email = email;
        this.role = role;
    }

    public static Account guest() {
        return new Account(GUEST_EMAIL, "GUEST");
    }

    public static Account member(String email) {
        return new Account(email, "MEMBER");
    }

    public static Account admin(String email) {
        return new Account(email, "ADMIN");
    }

    public String email() {
        return email;
    }

    public String role() {
        return role;
    }
}
