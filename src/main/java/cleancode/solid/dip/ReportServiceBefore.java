package cleancode.solid.dip;

/**
 * [응용 과제] Before — 고수준 정책이 저수준 구체(ConsolePrinter)를 직접 new 한다.
 *
 * 출력을 파일로 바꾸려면 이 고수준 클래스를 열어 고쳐야 한다.
 */
public class ReportServiceBefore {

    private final ConsolePrinter printer = new ConsolePrinter();

    public String report(String content) {
        return printer.print(content);
    }
}
