package cleancode.solid.lsp;

/**
 * Before — 직사각형.
 *
 * 너비와 높이를 따로 정할 수 있다는 게 이 타입의 "약속"이다.
 * setWidth(5) 뒤 setHeight(4) 를 하면 너비 5·높이 4 가 그대로 유지된다.
 */
public class Rectangle {

    protected int width;
    protected int height;

    public void setWidth(int width) {
        this.width = width;
    }

    public void setHeight(int height) {
        this.height = height;
    }

    public int area() {
        return width * height;
    }
}
