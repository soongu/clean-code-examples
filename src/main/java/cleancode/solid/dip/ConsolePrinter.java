package cleancode.solid.dip;

/**
 * [응용 과제] Before — 저수준 구체. 콘솔로 출력하는 한 가지 방법일 뿐이다.
 */
public class ConsolePrinter {

    public String print(String content) {
        return "[콘솔] " + content;
    }
}
