package cleancode.refactoring.exercise;

/**
 * [과제 2 응용] 늘 함께 다니는 (가로·세로·단가)를 하나의 "벽" 개념으로 묶은 매개변수 객체.
 */
public record Wall(int width, int height, int pricePerArea) {
}
