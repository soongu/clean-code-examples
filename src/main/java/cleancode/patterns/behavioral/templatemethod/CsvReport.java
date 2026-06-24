package cleancode.patterns.behavioral.templatemethod;

/**
 * 자식 — 본문 한 칸만 CSV 형식으로 채운다. 헤더·푸터 절차는 부모에게서 그대로 물려받는다.
 */
public class CsvReport extends ReportGenerator {

    @Override
    protected String body() {
        return "이름,점수\n홍길동,90";
    }
}
