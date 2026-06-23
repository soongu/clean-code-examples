package cleancode.errors.nullreturn;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class NullReturnTest {

    private final List<Member> members = List.of(
            new Member(1L, "재훈", "VIP"),
            new Member(2L, "지수", "BASIC")
    );

    @DisplayName("매칭이 있으면 Before/After 둘 다 같은 결과를 돌려준다")
    @Test
    void sameResultWhenMatchExists() {
        NullReturningMemberFinder before = new NullReturningMemberFinder(members);
        MemberFinder after = new MemberFinder(members);

        assertEquals(before.findByGrade("VIP"), after.findByGrade("VIP"));
    }

    @DisplayName("After: 매칭이 없으면 null 이 아니라 빈 리스트를 돌려준다")
    @Test
    void afterReturnsEmptyListWhenNoMatch() {
        MemberFinder after = new MemberFinder(members);

        List<Member> result = after.findByGrade("GOLD");
        assertTrue(result.isEmpty());
    }

    @DisplayName("After: 빈 리스트라 호출부가 null 검사 없이 그냥 순회해도 안전하다")
    @Test
    void afterCanBeIteratedWithoutNullCheck() {
        MemberFinder after = new MemberFinder(members);

        int count = 0;
        for (Member ignored : after.findByGrade("GOLD")) {
            count++;
        }
        assertEquals(0, count);
    }

    @DisplayName("Before: 매칭이 없으면 null 을 돌려준다 — 그대로 순회하면 NPE 가 난다")
    @Test
    void beforeReturnsNullAndIteratingThrows() {
        NullReturningMemberFinder before = new NullReturningMemberFinder(members);

        List<Member> result = before.findByGrade("GOLD");
        assertNull(result);
        assertThrows(NullPointerException.class, () -> {
            for (Member ignored : result) {
                // null 을 순회하려는 순간 NPE
            }
        });
    }

    @DisplayName("Null Object: 미지의 등급은 NoDiscountPolicy 가 적용돼 원가 그대로다")
    @Test
    void unknownGradeAppliesNoDiscount() {
        DiscountPolicyFinder finder = new DiscountPolicyFinder();

        DiscountPolicy policy = finder.findByGrade("UNKNOWN");
        assertEquals(10000, policy.applyTo(10000));
    }

    @DisplayName("Null Object: VIP 등급은 기본 정책으로 10% 할인이 적용된다")
    @Test
    void vipGradeAppliesBasicDiscount() {
        DiscountPolicyFinder finder = new DiscountPolicyFinder();

        DiscountPolicy policy = finder.findByGrade("VIP");
        assertEquals(9000, policy.applyTo(10000));
    }
}
