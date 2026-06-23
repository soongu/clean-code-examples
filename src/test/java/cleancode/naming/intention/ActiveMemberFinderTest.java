package cleancode.naming.intention;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class ActiveMemberFinderTest {

    @Test
    @DisplayName("이름만 바꾼 리팩토링은 활성 회원 필터링 결과를 그대로 보존한다")
    void renamingPreservesBehavior() {
        List<Member> members = List.of(
                new Member("kuromi", true),
                new Member("mamel", false),
                new Member("pikachu", true)
        );

        List<Member> before = new ActiveMemberFinderBefore().f(members);
        List<Member> after = new ActiveMemberFinderAfter().findActiveMembers(members);

        assertEquals(before, after);
        assertEquals(2, after.size());
    }
}
