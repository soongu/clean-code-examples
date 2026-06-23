package cleancode.patterns.creational.staticfactory;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class StaticFactoryTest {

    @DisplayName("Before: public 생성자로도 만들 수는 있지만 역할 문자열을 호출부가 직접 적는다")
    @Test
    void beforeExposesConstructor() {
        AccountBefore guest = new AccountBefore("guest@noreply", "GUEST");

        assertEquals("guest@noreply", guest.email());
        assertEquals("GUEST", guest.role());
    }

    @DisplayName("After: 이름 있는 정적 팩토리가 생성 세부를 감추고 의도를 드러낸다")
    @Test
    void staticFactoryNamesTheIntent() {
        Account guest = Account.guest();
        Account member = Account.member("jaehoon@spartaclub.kr");
        Account admin = Account.admin("admin@spartaclub.kr");

        assertEquals("GUEST", guest.role());
        assertEquals("guest@noreply", guest.email());
        assertEquals("MEMBER", member.role());
        assertEquals("jaehoon@spartaclub.kr", member.email());
        assertEquals("ADMIN", admin.role());
    }
}
