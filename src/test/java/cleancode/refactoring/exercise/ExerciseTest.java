package cleancode.refactoring.exercise;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

/**
 * D-1 과제 풀이 검증 — 세 과제 모두 리팩토링 전후가 같은 결과를 내는지(행동 보존)로 채점한다.
 */
class ExerciseTest {

    @DisplayName("[과제 1] 함수 추출 후에도 등급 문자열이 그대로다")
    @Test
    void monthlyGradePreserved() {
        MonthlyGradeBefore before = new MonthlyGradeBefore();
        MonthlyGrade after = new MonthlyGrade();

        assertEquals("점수 500점, 등급 GOLD", after.monthlyGrade(50, 0, 0));
        assertEquals("점수 200점, 등급 SILVER", after.monthlyGrade(20, 0, 0));
        assertEquals("점수 0점, 등급 BRONZE", after.monthlyGrade(0, 0, 0));

        assertEquals(before.monthlyGrade(50, 0, 0), after.monthlyGrade(50, 0, 0));
        assertEquals(before.monthlyGrade(-100, 0, 0), after.monthlyGrade(-100, 0, 0));
        assertEquals(before.monthlyGrade(10, 30, 40), after.monthlyGrade(10, 30, 40));
    }

    @DisplayName("[과제 2] 매개변수 객체로 묶어도 도배 비용은 같다")
    @Test
    void wallpaperCostPreserved() {
        WallpaperCostBefore before = new WallpaperCostBefore();
        WallpaperCost after = new WallpaperCost();
        Wall wall = new Wall(3, 4, 1000);

        assertEquals(12000, after.cost(wall));
        assertEquals(13200, after.costWithMargin(wall));

        assertEquals(before.wallpaperCost(3, 4, 1000), after.cost(wall));
        assertEquals(before.wallpaperCostWithMargin(3, 4, 1000), after.costWithMargin(wall));
    }

    @DisplayName("[과제 3] 다형성으로 바꿔도 수수료와 이름이 switch 와 일치한다")
    @Test
    void paymentMethodPreserved() {
        PaymentFeeBefore before = new PaymentFeeBefore();

        assertEquals(before.fee("CARD", 10000), PaymentMethod.CARD.fee(10000));
        assertEquals(before.fee("BANK", 10000), PaymentMethod.BANK.fee(10000));
        assertEquals(before.fee("PHONE", 10000), PaymentMethod.PHONE.fee(10000));

        assertEquals(before.label("CARD"), PaymentMethod.CARD.label());
        assertEquals(before.label("BANK"), PaymentMethod.BANK.label());
        assertEquals(before.label("PHONE"), PaymentMethod.PHONE.label());
    }
}
