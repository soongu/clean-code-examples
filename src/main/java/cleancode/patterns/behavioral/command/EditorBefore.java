package cleancode.patterns.behavioral.command;

/**
 * Before — 동작을 그 자리에서 바로 수행한다. 한 일은 흔적도 없이 사라진다.
 *
 * append 는 글자를 곧장 붙일 뿐, "무엇을 했는지"를 어디에도 남기지 않는다. 그래서 방금 한 일을
 * 되돌릴 방법이 없고, 작업을 모아 뒀다가 나중에 실행하거나 로그로 남기는 것도 불가능하다.
 */
public class EditorBefore {

    private final StringBuilder text = new StringBuilder();

    public void append(String s) {
        text.append(s);
    }

    public String content() {
        return text.toString();
    }
}
