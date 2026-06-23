package cleancode.errors.optional;

import java.util.List;
import java.util.Optional;

/**
 * 이메일로 회원을 찾는 조회기.
 *
 * "있을 수도, 없을 수도 있다" 는 사실을 반환 타입 Optional 로 드러낸다.
 * null 을 돌려주는 대신 Optional 로 감싸므로, 호출부가 "없을 수 있음" 을
 * 시그니처만 보고도 알아채고 그에 맞게 처리하게 된다.
 *
 * 주의: Optional 은 "반환값" 에만 쓴다.
 * 필드·파라미터·컬렉션의 원소 타입으로 Optional 을 쓰는 것은 남용이다.
 */
public class MemberDirectory {

    private final List<Member> members;

    public MemberDirectory(List<Member> members) {
        this.members = members;
    }

    /** 이메일로 회원을 찾는다. 없으면 Optional.empty() 를 반환한다. */
    public Optional<Member> findByEmail(String email) {
        for (Member member : members) {
            if (member.email().equals(email)) {
                return Optional.of(member);
            }
        }
        return Optional.empty();
    }
}
