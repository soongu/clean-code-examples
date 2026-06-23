package cleancode.objects.datastructure;

/**
 * 자료구조 버전의 직사각형.
 * 데이터만 담고 있으며, 넓이 계산은 외부 AreaCalculator 가 담당한다.
 */
public record RectangleData(double width, double height) {
}
