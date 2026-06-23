package cleancode.solid.composition;

import java.util.Collection;
import java.util.Set;

/**
 * After — 상속 대신 컴포지션(조합). Set 을 "필드로 가지고(has-a)" 일을 위임한다.
 *
 * 우리는 더 이상 HashSet 의 자식이 아니다. Set 이라는 약속 하나를 품고, 필요한 일만
 * 그 안쪽 set 에 넘긴다(위임). addAll() 안에서 일어나는 내부 add() 호출은 "감싼 set 의 것"
 * 이라 우리 카운트를 건드리지 못한다. 그래서 3개를 넣으면 정확히 3으로 센다.
 *
 * 부모의 내부 구현에 묶이지 않고, 내가 공개할 기능만 골라 노출한다 — 조합의 힘이다.
 */
public class CountingSet<E> {

    private final Set<E> set;
    private int addCount = 0;

    public CountingSet(Set<E> set) {
        this.set = set;
    }

    public boolean add(E element) {
        addCount++;
        return set.add(element);
    }

    public boolean addAll(Collection<? extends E> elements) {
        addCount += elements.size();
        return set.addAll(elements);
    }

    public int getAddCount() {
        return addCount;
    }

    public boolean contains(E element) {
        return set.contains(element);
    }

    public int size() {
        return set.size();
    }
}
