package cleancode.solid.lsp;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class LspTest {

    private final GeometryClient client = new GeometryClient();

    @DisplayName("Before: Rectangle 은 너비5·높이4 → 넓이 20, 부모의 약속을 지킨다")
    @Test
    void rectangleHonorsContract() {
        assertEquals(20, client.resizeAndArea(new Rectangle()));
    }

    @DisplayName("Before: Square 는 같은 호출에 넓이 16 → 부모의 약속을 깬다(LSP 위반)")
    @Test
    void squareBreaksContract() {
        int area = client.resizeAndArea(new Square());

        assertEquals(16, area);
        assertNotEquals(20, area);
    }

    @DisplayName("After: 상속을 끊은 Shape 는 무엇을 넣어도 넓이가 정확하다")
    @Test
    void shapesSubstituteCleanly() {
        Shape rectangle = new RectangleShape(5, 4);
        Shape square = new SquareShape(4);

        assertEquals(20, rectangle.area());
        assertEquals(16, square.area());
    }
}
