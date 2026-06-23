package cleancode.errors.exceptions;

/**
 * Before 호출부 — 에러 코드를 if-else 로 일일이 검사한다.
 *
 * 반환값이 0 인지, -1 인지, -2 인지 모두 호출부가 알아서 분기한다.
 * 정상 흐름(차감 성공)이 에러 분기에 파묻혀 잘 보이지 않는다.
 */
public class ErrorCodePointClient {

    private final ErrorCodePointService service;

    public ErrorCodePointClient(ErrorCodePointService service) {
        this.service = service;
    }

    /** 차감을 시도하고, 에러 코드에 따라 안내 문구를 만든다. */
    public String pay(Long memberId, int amount) {
        int result = service.withdraw(memberId, amount);
        if (result == ErrorCodePointService.MEMBER_NOT_FOUND) {
            return "회원을 찾을 수 없습니다.";
        } else if (result == ErrorCodePointService.INSUFFICIENT_POINT) {
            return "포인트가 부족합니다.";
        } else {
            return "결제 완료";
        }
    }
}
