package cleancode.solid.lsp;

/**
 * After — 불변 직사각형.
 *
 * 만들 때 너비·높이를 정하고 나면 바뀌지 않는다(setter 없음).
 * 바꿀 수 없으니 "한 변을 바꾸면 다른 변이 따라 바뀌는" 위반 자체가 생길 수 없다.
 */
public record RectangleShape(int width, int height) implements Shape {

    @Override
    public int area() {
        return width * height;
    }
}
