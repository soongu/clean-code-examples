package cleancode.solid.dip;

/**
 * Before — 고수준 정책이 저수준 구체에 직접 매달린다.
 *
 * OrderServiceBefore(고수준 업무 규칙)가 InMemoryOrderRepository(저수준 저장 방식)를
 * 자기 손으로 직접 new 한다. 저장 방식을 바꾸려면 이 고수준 클래스를 열어 고쳐야 한다.
 * "위(정책)가 아래(구체)를 직접 끌어다 쓰는" 의존 방향이라, 아래가 바뀌면 위가 흔들린다.
 */
public class OrderServiceBefore {

    private final InMemoryOrderRepository repository = new InMemoryOrderRepository();

    public void place(String item) {
        repository.save(item);
    }

    public int orderCount() {
        return repository.count();
    }
}
