package cleancode.solid.composition;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/**
 * [심화 과제] After — 상속 대신 List 를 품고(has-a) 일을 위임한다.
 *
 * 부모의 내부 구현에 기대지 않으니, addAll() 안에서 로그를 우리가 직접 챙긴다.
 * add 한 건이든 일괄이든 빠짐없이 로그가 남는다.
 */
public class LoggingListComposed<E> {

    private final List<E> list;
    private final List<String> logs = new ArrayList<>();

    public LoggingListComposed(List<E> list) {
        this.list = list;
    }

    public boolean add(E element) {
        logs.add("추가: " + element);
        return list.add(element);
    }

    public boolean addAll(Collection<? extends E> elements) {
        for (E element : elements) {
            logs.add("추가: " + element);
        }
        return list.addAll(elements);
    }

    public List<String> getLogs() {
        return logs;
    }

    public int size() {
        return list.size();
    }
}
