package cleancode.patterns.behavioral.templatemethod;

/**
 * 자식 — 본문 한 칸만 HTML 형식으로 채운다. 나머지 절차는 부모와 똑같다.
 */
public class HtmlReport extends ReportGenerator {

    @Override
    protected String body() {
        return "<table><tr><td>홍길동</td><td>90</td></tr></table>";
    }
}
