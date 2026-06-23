package cleancode.solid.srp;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class SrpTest {

    private final List<Integer> amounts = List.of(10_000, 25_000, 5_000);

    @DisplayName("책임을 분리해도 매출 집계 결과는 그대로다")
    @Test
    void totalIsPreserved() {
        OrderReportBefore before = new OrderReportBefore(amounts);
        SalesCalculator calculator = new SalesCalculator();

        assertEquals(before.totalSales(), calculator.total(amounts));
    }

    @DisplayName("책임을 분리해도 HTML 출력 결과는 그대로다")
    @Test
    void htmlIsPreserved() {
        OrderReportBefore before = new OrderReportBefore(amounts);
        SalesReportFormatter formatter = new SalesReportFormatter();

        assertEquals(before.toHtml(), formatter.toHtml(new SalesCalculator().total(amounts)));
    }

    @DisplayName("책임을 분리해도 파일 이름 규칙은 그대로다")
    @Test
    void fileNameIsPreserved() {
        OrderReportBefore before = new OrderReportBefore(amounts);
        ReportFileName fileName = new ReportFileName();

        assertEquals(before.fileName("2026-06-23"), fileName.of("2026-06-23"));
    }
}
