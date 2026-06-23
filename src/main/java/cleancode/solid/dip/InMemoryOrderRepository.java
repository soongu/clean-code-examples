package cleancode.solid.dip;

import java.util.ArrayList;
import java.util.List;

/**
 * After — 저수준 구체(detail). OrderRepository 약속을 구현한다.
 *
 * 저장 방식의 "한 가지 선택지"일 뿐이다. 파일이든 DB든 다른 구현으로 갈아 끼워도
 * 고수준 모듈은 한 줄도 바뀌지 않는다.
 */
public class InMemoryOrderRepository implements OrderRepository {

    private final List<String> items = new ArrayList<>();

    @Override
    public void save(String item) {
        items.add(item);
    }

    @Override
    public int count() {
        return items.size();
    }
}
