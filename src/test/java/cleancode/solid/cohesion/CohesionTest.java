package cleancode.solid.cohesion;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class CohesionTest {

    @DisplayName("낮은 응집 클래스를 쪼개도 급여 계산 결과는 그대로다")
    @Test
    void payIsPreservedAfterSplit() {
        LowCohesionEmployee before = new LowCohesionEmployee(2_000_000, 20, "지수", "jisoo@test.com");
        Payroll payroll = new Payroll(2_000_000, 20);

        assertEquals(before.monthlyPay(), payroll.monthlyPay());
    }

    @DisplayName("낮은 응집 클래스를 쪼개도 프로필 카드 결과는 그대로다")
    @Test
    void profileIsPreservedAfterSplit() {
        LowCohesionEmployee before = new LowCohesionEmployee(2_000_000, 20, "지수", "jisoo@test.com");
        EmployeeProfile profile = new EmployeeProfile("지수", "jisoo@test.com");

        assertEquals(before.profileCard(), profile.card());
    }

    @DisplayName("급여는 기본급 + 일한 시간 × 시급으로 계산된다")
    @Test
    void payIsBaseSalaryPlusHourlyTimesHours() {
        Payroll payroll = new Payroll(2_000_000, 20);

        assertEquals(2_000_000 + 20 * 15_000, payroll.monthlyPay());
    }
}
