package cleancode.solid.srp;

/**
 * After — 책임 하나: 리포트 화면 표현.
 *
 * 바뀔 이유는 "디자인이 바뀔 때" 하나뿐. (디자인팀만 이 클래스를 건드린다)
 */
public class SalesReportFormatter {

    public String toHtml(int totalSales) {
        return "<p>총 매출: " + totalSales + "원</p>";
    }
}
