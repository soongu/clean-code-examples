package cleancode.patterns.behavioral.command;

/**
 * 요청을 실제로 수행하는 대상(리시버). 커맨드는 이 객체에게 일을 시킨다.
 */
public class Document {

    private final StringBuilder text = new StringBuilder();

    public void append(String s) {
        text.append(s);
    }

    public void deleteLast(int count) {
        text.delete(text.length() - count, text.length());
    }

    public String content() {
        return text.toString();
    }
}
