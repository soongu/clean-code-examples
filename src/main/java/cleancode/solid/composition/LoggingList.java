package cleancode.solid.composition;

import java.util.ArrayList;
import java.util.List;

/**
 * [심화 과제] Before — ArrayList 를 상속해 add() 를 오버라이드하고 로그를 쌓으려 한다.
 *
 * add() 하나씩 넣으면 로그가 잘 쌓이지만, addAll() 로 한꺼번에 넣으면 로그가 빠진다.
 * Step 4 의 HashSet 과 달리 ArrayList.addAll() 은 내부에서 add() 를 부르지 않고
 * 배열을 통째로 복사하기 때문이다 — 부모의 내부 구현이 달라 자식 동작이 소리 없이 어긋난다.
 */
public class LoggingList<E> extends ArrayList<E> {

    private final List<String> logs = new ArrayList<>();

    @Override
    public boolean add(E element) {
        logs.add("추가: " + element);
        return super.add(element);
    }

    public List<String> getLogs() {
        return logs;
    }
}
