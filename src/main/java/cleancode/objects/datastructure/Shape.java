package cleancode.objects.datastructure;

/**
 * 객체 버전의 도형 인터페이스.
 * 각 도형이 자신의 넓이 계산 방법을 스스로 가지고 있다.
 * 새 도형 타입을 추가할 때 이 인터페이스를 구현하기만 하면 된다.
 */
public interface Shape {
    double area();
}
