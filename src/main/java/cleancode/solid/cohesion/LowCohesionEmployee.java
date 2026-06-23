package cleancode.solid.cohesion;

/**
 * Before — 낮은 응집(low cohesion).
 *
 * 한 클래스 안에 성격이 다른 두 무리가 섞여 있다.
 * monthlyPay() 는 baseSalary·workedHours 만 쓰고,
 * profileCard() 는 name·email 만 쓴다.
 * 두 메서드가 공유하는 필드가 하나도 없다 — 사실상 두 클래스가 한 몸에 끼어 있는 셈.
 */
public class LowCohesionEmployee {

    private static final int HOURLY_WAGE = 15_000;

    private final int baseSalary;
    private final int workedHours;
    private final String name;
    private final String email;

    public LowCohesionEmployee(int baseSalary, int workedHours, String name, String email) {
        this.baseSalary = baseSalary;
        this.workedHours = workedHours;
        this.name = name;
        this.email = email;
    }

    /** 급여 무리 — baseSalary, workedHours 만 만진다. */
    public int monthlyPay() {
        return baseSalary + workedHours * HOURLY_WAGE;
    }

    /** 프로필 무리 — name, email 만 만진다. (급여와 아무 상관이 없다) */
    public String profileCard() {
        return name + " <" + email + ">";
    }
}
