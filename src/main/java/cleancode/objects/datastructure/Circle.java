package cleancode.objects.datastructure;

/**
 * 객체 버전의 원.
 * 넓이 계산 방법을 스스로 가지고 있다.
 */
public class Circle implements Shape {

    private final double radius;

    public Circle(double radius) {
        this.radius = radius;
    }

    @Override
    public double area() {
        return Math.PI * radius * radius;
    }
}
