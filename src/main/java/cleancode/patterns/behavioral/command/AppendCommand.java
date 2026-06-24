package cleancode.patterns.behavioral.command;

/**
 * 커맨드 구현 — "이 문서에 이 글자를 붙여라"라는 요청을 객체로 포장한다.
 *
 * 어떤 문서에 무엇을 붙였는지를 기억해 두기에, undo 에서 붙인 만큼 정확히 지워 되돌릴 수 있다.
 */
public class AppendCommand implements Command {

    private final Document document;
    private final String text;

    public AppendCommand(Document document, String text) {
        this.document = document;
        this.text = text;
    }

    @Override
    public void execute() {
        document.append(text);
    }

    @Override
    public void undo() {
        document.deleteLast(text.length());
    }
}
