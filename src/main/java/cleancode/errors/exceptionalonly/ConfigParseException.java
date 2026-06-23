package cleancode.errors.exceptionalonly;

/**
 * 설정을 읽지 못했을 때 던지는 우리 도메인의 unchecked 예외.
 *
 * 저수준의 checked 예외(아래 ConfigLoader 참조)를 이 예외로 감싸,
 * 호출부가 우리 언어(설정 파싱 실패)로만 오류를 다루게 한다.
 */
public class ConfigParseException extends RuntimeException {

    public ConfigParseException(String message, Throwable cause) {
        super(message, cause);
    }
}
