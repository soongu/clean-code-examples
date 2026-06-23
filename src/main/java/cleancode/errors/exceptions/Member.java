package cleancode.errors.exceptions;

/**
 * 포인트를 가진 회원. Before/After 가 공유하는 단순 도메인 객체.
 */
public class Member {

    private final Long id;
    private int point;

    public Member(Long id, int point) {
        this.id = id;
        this.point = point;
    }

    public Long getId() {
        return id;
    }

    public int getPoint() {
        return point;
    }

    void deductPoint(int amount) {
        this.point -= amount;
    }
}
