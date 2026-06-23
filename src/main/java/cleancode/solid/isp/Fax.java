package cleancode.solid.isp;

/**
 * After — 역할별로 쪼갠 인터페이스 ③: 팩스.
 *
 * 팩스 기능이 필요한 기기만 이 약속을 구현한다.
 */
public interface Fax {

    String fax(String document);
}
