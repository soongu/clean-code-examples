package cleancode.errors.exceptions;

/**
 * 회원을 찾지 못했을 때 던지는 예외.
 *
 * -1 같은 숫자 대신, 이름 자체가 "무엇이 잘못됐는지" 를 말해 준다.
 * RuntimeException 을 상속해 호출부가 try-catch 를 강제당하지 않는다.
 */
public class MemberNotFoundException extends RuntimeException {

    public MemberNotFoundException(Long memberId) {
        super("회원을 찾을 수 없습니다. id=" + memberId);
    }
}
