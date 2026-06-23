package cleancode.solid.lsp;

/**
 * Rectangle 의 약속만 믿고 쓰는 코드.
 *
 * "너비 5, 높이 4 로 맞췄으니 넓이는 20"이라고 당연히 기대한다.
 * Rectangle 을 넣으면 그 기대가 맞고, Square 를 넣으면 깨진다 — 바로 그게 LSP 위반의 증거.
 */
public class GeometryClient {

    public int resizeAndArea(Rectangle rectangle) {
        rectangle.setWidth(5);
        rectangle.setHeight(4);
        return rectangle.area();
    }
}
