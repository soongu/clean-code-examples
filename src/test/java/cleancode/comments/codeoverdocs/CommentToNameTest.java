package cleancode.comments.codeoverdocs;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class CommentToNameTest {

    @Test
    @DisplayName("주석을 설명 변수(이름)로 바꿔도 탈퇴 가능 판정은 모든 경우에 동일하다")
    void explainingVariablesPreserveBehavior() {
        CommentToNameBefore before = new CommentToNameBefore();
        CommentToNameAfter after = new CommentToNameAfter();

        Member[] cases = {
                new Member(10, false, 0),    // 모두 충족 → true
                new Member(3, false, 0),     // 쿨다운 미달 → false
                new Member(10, true, 0),     // 정지 상태 → false
                new Member(10, false, 500),  // 포인트 남음 → false
                new Member(7, false, 0)      // 경계값(7일) → true
        };

        for (Member member : cases) {
            assertEquals(before.canWithdraw(member), after.canWithdraw(member));
        }
    }
}
