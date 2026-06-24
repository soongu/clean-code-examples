package cleancode.patterns.behavioral.command;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class CommandTest {

    @DisplayName("커맨드를 실행하면 문서에 반영된다")
    @Test
    void executeAppliesToDocument() {
        Document doc = new Document();
        Editor editor = new Editor();

        editor.run(new AppendCommand(doc, "안녕"));
        editor.run(new AppendCommand(doc, "하세요"));

        assertEquals("안녕하세요", doc.content());
    }

    @DisplayName("요청을 객체로 쌓아 두었기에 실행 취소가 된다")
    @Test
    void undoReversesLastCommand() {
        Document doc = new Document();
        Editor editor = new Editor();

        editor.run(new AppendCommand(doc, "안녕"));
        editor.run(new AppendCommand(doc, "하세요"));

        editor.undo();
        assertEquals("안녕", doc.content());

        editor.undo();
        assertEquals("", doc.content());
    }
}
