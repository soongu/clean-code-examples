package cleancode.patterns.behavioral.templatemethod;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class TemplateMethodTest {

    @DisplayName("뼈대(헤더·푸터)는 고정되고 본문만 자식마다 다르다")
    @Test
    void skeletonFixedBodyVaries() {
        String csv = new CsvReport().generate();
        String html = new HtmlReport().generate();

        // 헤더·푸터 절차는 두 리포트가 똑같다
        assertTrue(csv.startsWith("[리포트 시작]"));
        assertTrue(csv.endsWith("[리포트 끝]"));
        assertTrue(html.startsWith("[리포트 시작]"));
        assertTrue(html.endsWith("[리포트 끝]"));

        // 본문 한 칸만 형식이 다르다
        assertTrue(csv.contains("이름,점수"));
        assertTrue(html.contains("<table>"));
    }
}
