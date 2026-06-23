package cleancode.functions.small;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class WithdrawTest {

    @DisplayName("함수를 작게 추출해도 자격을 통과한 회원의 탈퇴 결과는 그대로다")
    @Test
    void eligibleMemberKeepsSameResult() {
        Member eligible = new Member("재훈", 10, false, 0);

        WithdrawResult before = new WithdrawBefore().withdraw(eligible);
        WithdrawResult after = new WithdrawAfter().withdraw(eligible);

        assertEquals(before, after);
        assertEquals(true, after.approved());
    }

    @DisplayName("함수를 작게 추출해도 자격 미달 회원의 탈퇴 결과는 그대로다")
    @Test
    void ineligibleMemberKeepsSameResult() {
        Member tooEarly = new Member("민지", 3, false, 0);
        Member suspended = new Member("승우", 10, true, 0);
        Member hasPoint = new Member("지수", 10, false, 500);

        assertEquals(new WithdrawBefore().withdraw(tooEarly), new WithdrawAfter().withdraw(tooEarly));
        assertEquals(new WithdrawBefore().withdraw(suspended), new WithdrawAfter().withdraw(suspended));
        assertEquals(new WithdrawBefore().withdraw(hasPoint), new WithdrawAfter().withdraw(hasPoint));
        assertEquals(false, new WithdrawAfter().withdraw(tooEarly).approved());
    }
}
