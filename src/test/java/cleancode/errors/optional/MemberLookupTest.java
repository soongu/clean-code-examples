package cleancode.errors.optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import java.util.Optional;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class MemberLookupTest {

    private final MemberDirectory directory = new MemberDirectory(List.of(
            new Member(1L, "jaehoon@example.com", "재훈"),
            new Member(2L, "jisoo@example.com", "지수")
    ));
    private final MemberLookup lookup = new MemberLookup(directory);

    @DisplayName("존재하는 이메일이면 Optional 에 회원이 담겨 온다")
    @Test
    void findReturnsValueWhenPresent() {
        Optional<Member> result = directory.findByEmail("jaehoon@example.com");
        assertTrue(result.isPresent());
        assertEquals("재훈", result.get().name());
    }

    @DisplayName("없는 이메일이면 Optional.empty() 가 온다")
    @Test
    void findReturnsEmptyWhenAbsent() {
        Optional<Member> result = directory.findByEmail("none@example.com");
        assertTrue(result.isEmpty());
    }

    @DisplayName("orElseThrow: 반드시 있어야 하는데 없으면 예외를 던진다")
    @Test
    void getOrThrowThrowsWhenAbsent() {
        assertThrows(IllegalArgumentException.class,
                () -> lookup.getOrThrow("none@example.com"));
    }

    @DisplayName("orElse: 없으면 기본값(게스트)으로 대체한다")
    @Test
    void nameOrGuestFallsBackWhenAbsent() {
        assertEquals("게스트", lookup.nameOrGuest("none@example.com"));
        assertEquals("재훈", lookup.nameOrGuest("jaehoon@example.com"));
    }

    @DisplayName("map: 없으면 빈 Optional 이 그대로 흘러간다")
    @Test
    void mapKeepsEmptyWhenAbsent() {
        assertTrue(lookup.emailUpperCase("none@example.com").isEmpty());
        assertEquals("JAEHOON@EXAMPLE.COM",
                lookup.emailUpperCase("jaehoon@example.com").get());
    }
}
