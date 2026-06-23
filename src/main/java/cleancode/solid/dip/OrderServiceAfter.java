package cleancode.solid.dip;

/**
 * After — 고수준 정책이 추상(OrderRepository)에만 기댄다.
 *
 * 무엇을 저장소로 쓸지는 바깥에서 정해 생성자로 끼워 준다(의존성 주입).
 * - 저장 방식이 바뀌어도 이 클래스는 한 줄도 안 바뀐다.
 * - 테스트에서 가짜 저장소를 끼워 넣어 손쉽게 검증할 수 있다.
 *
 * DIP(원칙)는 "구체 말고 추상에 의존하라"는 방향을 말하고,
 * DI(의존성 주입)는 그 추상의 실제 구현을 "바깥에서 끼워 주는" 손기술이다.
 */
public class OrderServiceAfter {

    private final OrderRepository repository;

    public OrderServiceAfter(OrderRepository repository) {
        this.repository = repository;
    }

    public void place(String item) {
        repository.save(item);
    }

    public int orderCount() {
        return repository.count();
    }
}
