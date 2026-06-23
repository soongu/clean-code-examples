package cleancode.objects.datastructure;

/**
 * 객체 버전의 직사각형.
 * 넓이 계산 방법을 스스로 가지고 있다.
 *
 * 객체의 특성:
 * - 새 타입(삼각형 등)을 추가하기는 쉽다 — Shape 를 구현하는 새 클래스만 만들면 된다.
 * - 새 연산(둘레 계산 등)을 추가하기는 어렵다 — Shape 인터페이스를 바꾸면 모든 구현체를 손봐야 한다.
 */
public class Rectangle implements Shape {

    private final double width;
    private final double height;

    public Rectangle(double width, double height) {
        this.width = width;
        this.height = height;
    }

    @Override
    public double area() {
        return width * height;
    }
}
