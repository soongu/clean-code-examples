package cleancode.errors.exceptionalonly;

/**
 * 저수준 호출의 checked 예외를 우리 unchecked 예외로 감싸는 작은 예.
 *
 * 외부에서 온 checked 예외(NumberFormatException 은 unchecked 지만,
 * 여기서는 "저수준에서 던지는 기술적 예외" 를 흉내 낸다)를
 * 그대로 위로 흘리지 않고, 의미가 분명한 ConfigParseException 으로 변환한다.
 * 호출부는 저수준 예외 종류를 몰라도, 우리 도메인 예외만 알면 된다.
 */
public class ConfigLoader {

    /**
     * 문자열 설정값을 정수로 읽는다.
     *
     * @throws ConfigParseException 숫자가 아닌 값이 들어왔을 때
     */
    public int loadTimeout(String raw) {
        try {
            return Integer.parseInt(raw);
        } catch (NumberFormatException cause) {
            throw new ConfigParseException("타임아웃 설정이 숫자가 아닙니다: " + raw, cause);
        }
    }
}
