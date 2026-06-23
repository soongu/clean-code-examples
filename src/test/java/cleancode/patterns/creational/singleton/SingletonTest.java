package cleancode.patterns.creational.singleton;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class SingletonTest {

    @DisplayName("고전 싱글톤: getInstance 는 언제 불러도 같은 인스턴스를 돌려준다")
    @Test
    void getInstanceReturnsSameObject() {
        Settings first = Settings.getInstance();
        Settings second = Settings.getInstance();

        assertSame(first, second);
    }

    @DisplayName("싱글톤은 하나뿐이라 한쪽에 담은 값을 다른 쪽에서도 본다")
    @Test
    void singletonSharesState() {
        Settings.getInstance().set("theme", "dark");

        assertEquals("dark", Settings.getInstance().get("theme"));
    }

    @DisplayName("enum 싱글톤: INSTANCE 는 JVM 이 하나만 보장하는 가장 안전한 싱글톤")
    @Test
    void enumSingletonIsAlwaysOne() {
        EnumSettings first = EnumSettings.INSTANCE;
        EnumSettings second = EnumSettings.INSTANCE;

        assertSame(first, second);

        first.set("lang", "ko");
        assertEquals("ko", second.get("lang"));
    }
}
