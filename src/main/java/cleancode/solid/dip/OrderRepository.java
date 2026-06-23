package cleancode.solid.dip;

/**
 * After — 고수준 정책이 의존할 "추상(약속)".
 *
 * 주문을 어디에 어떻게 저장하는지는 이 약속 뒤로 숨긴다.
 * 고수준 모듈(OrderServiceAfter)은 이 인터페이스만 알고,
 * 실제 저장 방식(메모리·파일·DB…)은 바깥에서 끼워 넣는다.
 *
 * 핵심은 "방향"이다. 고수준이 저수준 구체를 내려다보며 직접 끌어다 쓰는 대신,
 * 둘 다 이 약속(추상)을 바라보게 만든다 — 이게 의존성 역전이다.
 */
public interface OrderRepository {

    void save(String item);

    int count();
}
