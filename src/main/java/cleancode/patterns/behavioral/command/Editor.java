package cleancode.patterns.behavioral.command;

import java.util.ArrayDeque;
import java.util.Deque;

/**
 * After — 커맨드를 실행하고 히스토리에 쌓아 두는 자리(인보커).
 *
 * 무슨 동작인지 직접 알지 않는다. 들어온 커맨드를 execute 로 실행하고 스택에 쌓아 둘 뿐이다.
 * undo 는 가장 최근 커맨드를 꺼내 그 커맨드 자신에게 되돌리라고 시킨다. 요청이 객체가 됐기에
 * 실행 취소가 자연스럽게 따라온다 — Before 에선 불가능했던 일이다.
 */
public class Editor {

    private final Deque<Command> history = new ArrayDeque<>();

    public void run(Command command) {
        command.execute();
        history.push(command);
    }

    public void undo() {
        if (!history.isEmpty()) {
            history.pop().undo();
        }
    }
}
