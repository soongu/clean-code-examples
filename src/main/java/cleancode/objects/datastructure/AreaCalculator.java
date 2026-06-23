package cleancode.objects.datastructure;

/**
 * 자료구조 버전: 외부 함수가 타입을 분기해 넓이를 계산한다.
 *
 * 자료구조 + 절차적 함수의 특성:
 * - 새 연산(둘레 계산 등)을 추가하기는 쉽다 — 이 클래스에 메서드 하나 추가하면 된다.
 * - 새 타입(삼각형 등)을 추가하기는 어렵다 — 모든 메서드의 분기 조건을 손봐야 한다.
 */
public class AreaCalculator {

    public double calculate(Object shape) {
        if (shape instanceof RectangleData r) {
            return r.width() * r.height();
        }
        if (shape instanceof CircleData c) {
            return Math.PI * c.radius() * c.radius();
        }
        throw new IllegalArgumentException("알 수 없는 도형: " + shape.getClass());
    }
}
