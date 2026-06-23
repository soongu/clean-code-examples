package cleancode.errors.exceptions;

/**
 * After — 정상 처리는 void, 비정상은 예외로 알리는 포인트 서비스.
 *
 * 반환값에 의미를 숨기지 않는다. 차감에 성공하면 그냥 끝나고,
 * 잘못된 상황은 이름이 분명한 예외로 던진다.
 * 덕분에 정상 흐름(차감)이 메서드 본문에 또렷하게 드러난다.
 */
public class PointService {

    private final MemberRepository repository;

    public PointService(MemberRepository repository) {
        this.repository = repository;
    }

    /**
     * 포인트를 차감한다.
     *
     * @throws MemberNotFoundException 회원이 없을 때
     * @throws InsufficientPointException 잔액이 부족할 때
     */
    public void withdraw(Long memberId, int amount) {
        Member member = repository.findById(memberId);
        if (member == null) {
            throw new MemberNotFoundException(memberId);
        }
        if (member.getPoint() < amount) {
            throw new InsufficientPointException(member.getPoint(), amount);
        }
        member.deductPoint(amount);
    }
}
