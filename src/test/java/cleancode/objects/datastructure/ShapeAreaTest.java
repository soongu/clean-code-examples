package cleancode.objects.datastructure;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class ShapeAreaTest {

    private static final double DELTA = 1e-9;

    @DisplayName("직사각형: 절차적 계산과 객체 계산의 넓이가 같다")
    @Test
    void rectangleAreaIsConsistentBetweenProceduralAndObject() {
        RectangleData data = new RectangleData(3.0, 4.0);
        Rectangle obj = new Rectangle(3.0, 4.0);
        AreaCalculator calculator = new AreaCalculator();

        assertEquals(calculator.calculate(data), obj.area(), DELTA);
    }

    @DisplayName("원: 절차적 계산과 객체 계산의 넓이가 같다")
    @Test
    void circleAreaIsConsistentBetweenProceduralAndObject() {
        CircleData data = new CircleData(1.0);
        Circle obj = new Circle(1.0);
        AreaCalculator calculator = new AreaCalculator();

        assertEquals(calculator.calculate(data), obj.area(), DELTA);
    }

    @DisplayName("직사각형 넓이는 가로 × 세로다")
    @Test
    void rectangleAreaEqualsWidthTimesHeight() {
        assertEquals(12.0, new Rectangle(3.0, 4.0).area(), DELTA);
    }

    @DisplayName("원 넓이는 π × r² 다")
    @Test
    void circleAreaEqualspiRSquared() {
        assertEquals(Math.PI, new Circle(1.0).area(), DELTA);
    }
}
