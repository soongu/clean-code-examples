package cleancode.errors.exceptions;

import java.util.HashMap;
import java.util.Map;

/**
 * 회원을 보관하는 아주 작은 저장소. Before/After 데모가 공유한다.
 *
 * 실제 DB 대신 메모리 맵 한 개로 충분하다. 찾는 회원이 없으면 null 을 돌려준다.
 */
public class MemberRepository {

    private final Map<Long, Member> store = new HashMap<>();

    public void save(Member member) {
        store.put(member.getId(), member);
    }

    /** id 로 회원을 찾는다. 없으면 null 을 반환한다. */
    public Member findById(Long id) {
        return store.get(id);
    }
}
