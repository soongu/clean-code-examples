package cleancode.solid.dip;

/**
 * [응용 과제] After — 출력 약속의 구현 ①: 콘솔. (Before 의 ConsolePrinter 와 같은 동작)
 */
public class ConsoleOutput implements OutputTarget {

    @Override
    public String output(String content) {
        return "[콘솔] " + content;
    }
}
