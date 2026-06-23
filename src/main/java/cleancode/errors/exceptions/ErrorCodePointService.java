package cleancode.errors.exceptions;

/**
 * Before — 결과를 에러 코드(int)로 돌려주는 포인트 차감 서비스.
 *
 * 정상이면 0, 회원이 없으면 -1, 잔액이 부족하면 -2 를 반환한다.
 * 호출부는 이 숫자가 무슨 뜻인지 외워서 중첩 if 로 분기해야 한다.
 * 숫자 자체에는 의미가 없어, -1 이 무엇인지 코드만 봐서는 알 수 없다.
 */
public class ErrorCodePointService {

    public static final int SUCCESS = 0;
    public static final int MEMBER_NOT_FOUND = -1;
    public static final int INSUFFICIENT_POINT = -2;

    private final MemberRepository repository;

    public ErrorCodePointService(MemberRepository repository) {
        this.repository = repository;
    }

    /**
     * 포인트를 차감한다.
     *
     * @return 0(성공) / -1(회원 없음) / -2(잔액 부족)
     */
    public int withdraw(Long memberId, int amount) {
        Member member = repository.findById(memberId);
        if (member == null) {
            return MEMBER_NOT_FOUND;
        }
        if (member.getPoint() < amount) {
            return INSUFFICIENT_POINT;
        }
        member.deductPoint(amount);
        return SUCCESS;
    }
}
