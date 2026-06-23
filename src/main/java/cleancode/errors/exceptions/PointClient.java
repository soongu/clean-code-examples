package cleancode.errors.exceptions;

/**
 * After 호출부 — 정상 흐름만 적고, 비정상은 예외 처리에 맡긴다.
 *
 * 에러 코드를 외워 if 로 분기하지 않는다.
 * 정상 시나리오(차감 → 완료)가 한눈에 읽힌다.
 */
public class PointClient {

    private final PointService service;

    public PointClient(PointService service) {
        this.service = service;
    }

    /** 차감을 시도한다. 문제가 생기면 예외가 위로 전달된다. */
    public String pay(Long memberId, int amount) {
        service.withdraw(memberId, amount);
        return "결제 완료";
    }
}
