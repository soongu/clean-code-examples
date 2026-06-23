package cleancode.solid.isp;

/**
 * After — 역할별로 쪼갠 인터페이스 ②: 스캔.
 *
 * 스캔 기능이 필요한 기기만 이 약속을 구현한다.
 */
public interface Scanner {

    String scan();
}
