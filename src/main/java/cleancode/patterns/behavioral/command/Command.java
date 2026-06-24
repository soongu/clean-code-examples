package cleancode.patterns.behavioral.command;

/**
 * 커맨드(Command) — "요청 하나"를 객체로 포장한 약속.
 *
 * 무엇을 할지(execute)와 그걸 어떻게 되돌릴지(undo)를 한 객체가 함께 안다. 요청이 객체가 되면
 * 스택에 쌓아 실행 취소를 하거나, 큐에 담아 나중에 실행하거나, 로그로 남기는 일이 모두 가능해진다.
 */
public interface Command {

    void execute();

    void undo();
}
