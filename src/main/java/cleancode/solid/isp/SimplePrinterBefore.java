package cleancode.solid.isp;

/**
 * Before — 인쇄만 하는 프린터인데 뚱뚱한 인터페이스를 강요당한다.
 *
 * 쓰지도 않는 scan()·fax() 를 구현해야 해서, 어쩔 수 없이 예외를 던지는
 * "빈 껍데기" 메서드로 채운다. 이건 컴파일은 되지만, 호출하면 터지는 거짓 약속이다.
 */
public class SimplePrinterBefore implements AllInOneMachine {

    @Override
    public String print(String document) {
        return "[인쇄] " + document;
    }

    @Override
    public String scan() {
        throw new UnsupportedOperationException("이 프린터는 스캔을 지원하지 않습니다");
    }

    @Override
    public String fax(String document) {
        throw new UnsupportedOperationException("이 프린터는 팩스를 지원하지 않습니다");
    }
}
