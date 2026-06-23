package cleancode.solid.composition;

import java.util.Collection;
import java.util.HashSet;

/**
 * Before — 상속으로 기능을 덧붙이려다 부모의 내부 구현에 발이 묶인다(취약한 기반 클래스).
 *
 * HashSet 을 상속해 "몇 번 add 됐나" 를 세려고 했다. 그런데 HashSet.addAll() 은
 * 내부적으로 다시 add() 를 호출하도록 만들어져 있다. 우리가 add() 를 오버라이드했으니,
 * addAll(3개) 한 번이 addCount 를 3 더하고, 내부에서 add() 가 3번 더 불려 또 3을 더해
 * 결국 6으로 잘못 센다.
 *
 * 부모의 "보이지 않는 내부 호출"까지 알아야 자식을 옳게 짤 수 있다 — 이게 상속의 함정이다.
 */
public class CountingHashSet<E> extends HashSet<E> {

    private int addCount = 0;

    @Override
    public boolean add(E element) {
        addCount++;
        return super.add(element);
    }

    @Override
    public boolean addAll(Collection<? extends E> elements) {
        addCount += elements.size();
        return super.addAll(elements);
    }

    public int getAddCount() {
        return addCount;
    }
}
