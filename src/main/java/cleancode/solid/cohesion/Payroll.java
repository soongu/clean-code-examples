package cleancode.solid.cohesion;

/**
 * After — 높은 응집(high cohesion).
 *
 * 급여에 관한 필드와 메서드만 모았다.
 * 이 클래스의 모든 필드를 monthlyPay() 가 함께 쓴다 — 안의 것들이 한 가지 일로 뭉쳐 있다.
 */
public class Payroll {

    private static final int HOURLY_WAGE = 15_000;

    private final int baseSalary;
    private final int workedHours;

    public Payroll(int baseSalary, int workedHours) {
        this.baseSalary = baseSalary;
        this.workedHours = workedHours;
    }

    public int monthlyPay() {
        return baseSalary + workedHours * HOURLY_WAGE;
    }
}
