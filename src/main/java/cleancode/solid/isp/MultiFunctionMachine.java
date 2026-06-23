package cleancode.solid.isp;

/**
 * After — 세 기능을 다 갖춘 복합기는 필요한 역할 인터페이스를 골라 구현한다.
 *
 * 진짜로 세 기능을 다 하는 기기만 세 약속을 함께 구현한다.
 * "다 할 수 있는 기기" 와 "인쇄만 하는 기기" 가 서로의 사정에 묶이지 않는다.
 */
public class MultiFunctionMachine implements Printer, Scanner, Fax {

    @Override
    public String print(String document) {
        return "[인쇄] " + document;
    }

    @Override
    public String scan() {
        return "[스캔] 문서를 읽었습니다";
    }

    @Override
    public String fax(String document) {
        return "[팩스] " + document + " 전송";
    }
}
