package cleancode.solid.srp;

import java.util.List;

/**
 * Before — 한 클래스에 바뀔 이유가 세 개.
 *
 * - totalSales()  : 매출 집계 규칙이 바뀌면 (회계팀)
 * - toHtml()      : 리포트 화면 디자인이 바뀌면 (디자인팀)
 * - fileName()    : 저장 방식·파일 규칙이 바뀌면 (인프라팀)
 *
 * 서로 다른 세 부서의 요구가 한 클래스로 모인다.
 * 디자인만 손보려다 집계 코드까지 실수로 건드릴 수 있다 — 변경이 서로를 위협한다.
 */
public class OrderReportBefore {

    private final List<Integer> amounts;

    public OrderReportBefore(List<Integer> amounts) {
        this.amounts = amounts;
    }

    public int totalSales() {
        int total = 0;
        for (int amount : amounts) {
            total += amount;
        }
        return total;
    }

    public String toHtml() {
        return "<p>총 매출: " + totalSales() + "원</p>";
    }

    public String fileName(String date) {
        return "sales-" + date + ".html";
    }
}
