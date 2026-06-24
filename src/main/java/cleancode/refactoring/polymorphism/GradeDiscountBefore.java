package cleancode.refactoring.polymorphism;

/**
 * Before — 회원 등급 문자열로 분기하는 type code(타입 코드).
 *
 * 등급이 하나 늘 때마다 이 switch 에 case 를 더해야 한다. 그리고 '등급별로 다르게 동작하는' 메서드가
 * 곳곳에 생기면, 그때마다 똑같은 switch 가 복사돼 흩어진다 — C-3에서 본 '상태마다 같은 조건문이 중복되는' 그 냄새다.
 */
public class GradeDiscountBefore {

    public int discount(String grade, int amount) {
        switch (grade) {
            case "REGULAR":
                return 0;
            case "VIP":
                return amount * 10 / 100;
            case "VVIP":
                return amount * 20 / 100;
            default:
                throw new IllegalArgumentException("알 수 없는 등급: " + grade);
        }
    }
}
