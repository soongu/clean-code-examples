package cleancode.solid.cohesion;

/**
 * After — 높은 응집(high cohesion).
 *
 * 프로필 표시에 관한 필드와 메서드만 모았다.
 * 급여 무리와 떨어져 나와, 화면 표시가 바뀌어도 급여 코드는 건드릴 일이 없다.
 */
public class EmployeeProfile {

    private final String name;
    private final String email;

    public EmployeeProfile(String name, String email) {
        this.name = name;
        this.email = email;
    }

    public String card() {
        return name + " <" + email + ">";
    }
}
