package cleancode.solid.srp;

/**
 * After — 책임 하나: 저장 파일 이름 규칙.
 *
 * 바뀔 이유는 "저장 규칙이 바뀔 때" 하나뿐. (인프라팀만 이 클래스를 건드린다)
 */
public class ReportFileName {

    public String of(String date) {
        return "sales-" + date + ".html";
    }
}
