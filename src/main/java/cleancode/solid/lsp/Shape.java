package cleancode.solid.lsp;

/**
 * After — 두 도형의 공통 약속은 "넓이를 구할 수 있다"뿐.
 *
 * 정사각형을 직사각형의 자식으로 만들지 않는다.
 * 대신 둘 다 Shape 라는 약속을 각자 지킨다 — 무엇을 넣어도 area() 는 정확하다.
 */
public interface Shape {

    int area();
}
