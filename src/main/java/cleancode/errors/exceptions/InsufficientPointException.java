package cleancode.errors.exceptions;

/**
 * 포인트가 부족할 때 던지는 예외.
 *
 * -2 라는 숫자 대신, 부족했다는 사실과 맥락(보유/요청)을 함께 담는다.
 */
public class InsufficientPointException extends RuntimeException {

    public InsufficientPointException(int current, int requested) {
        super("포인트가 부족합니다. 보유=" + current + ", 요청=" + requested);
    }
}
