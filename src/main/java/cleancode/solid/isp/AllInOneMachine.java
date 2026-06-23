package cleancode.solid.isp;

/**
 * Before — 뚱뚱한 인터페이스(fat interface).
 *
 * 인쇄·스캔·팩스를 한 인터페이스에 다 몰아넣었다.
 * 이걸 구현하는 쪽은 자기가 쓰지 않는 기능까지 전부 떠안아야 한다.
 * 인쇄만 하는 단순 프린터도 scan()·fax() 를 억지로 구현하게 된다.
 */
public interface AllInOneMachine {

    String print(String document);

    String scan();

    String fax(String document);
}
