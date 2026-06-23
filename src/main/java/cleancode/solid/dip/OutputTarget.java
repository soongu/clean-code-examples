package cleancode.solid.dip;

/**
 * [응용 과제] After — 고수준이 의존할 '출력'이라는 약속(추상).
 *
 * 콘솔이든 파일이든, 어디로 내보내는지는 이 약속 뒤로 숨긴다.
 */
public interface OutputTarget {

    String output(String content);
}
