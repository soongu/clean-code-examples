package cleancode.solid.lsp;

/**
 * After — 불변 정사각형.
 *
 * 한 변(side)만 가진다. 직사각형을 흉내 내지 않으니 부모의 약속을 깰 일이 없다.
 * Shape 로서 area() 만 정확히 지키면 된다.
 */
public record SquareShape(int side) implements Shape {

    @Override
    public int area() {
        return side * side;
    }
}
