package cleancode.solid.lsp;

/**
 * Before — 정사각형이 직사각형을 상속한다(LSP 위반).
 *
 * "정사각형은 직사각형의 일종"이라는 수학적 직관으로 상속했지만,
 * 네 변이 같아야 하므로 한 변을 바꾸면 다른 변도 따라 바꾼다.
 * 그 결과 "너비와 높이를 따로 정한다"는 부모의 약속을 깬다.
 * Rectangle 을 기대하는 코드에 Square 를 넣으면 결과가 어긋난다 — 치환이 안 된다.
 */
public class Square extends Rectangle {

    @Override
    public void setWidth(int width) {
        this.width = width;
        this.height = width;
    }

    @Override
    public void setHeight(int height) {
        this.width = height;
        this.height = height;
    }
}
