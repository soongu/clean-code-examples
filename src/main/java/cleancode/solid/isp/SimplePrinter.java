package cleancode.solid.isp;

/**
 * After — 인쇄만 하는 프린터는 Printer 약속만 구현한다.
 *
 * 쓰지 않는 scan()·fax() 가 아예 없다. 강요받는 빈 껍데기 메서드가 사라졌다.
 */
public class SimplePrinter implements Printer {

    @Override
    public String print(String document) {
        return "[인쇄] " + document;
    }
}
