package cleancode.errors.nullreturn;

import java.util.ArrayList;
import java.util.List;

/**
 * After — 결과가 없으면 빈 리스트를 돌려주는 조회기.
 *
 * "없음" 을 null 로 표현하지 않는다. 빈 컬렉션도 똑같이 순회 가능하므로
 * 호출부는 null 검사 없이 그냥 for 문을 돌리면 된다.
 */
public class MemberFinder {

    private final List<Member> members;

    public MemberFinder(List<Member> members) {
        this.members = members;
    }

    /** 등급으로 회원을 찾는다. 없으면 빈 리스트를 반환한다. */
    public List<Member> findByGrade(String grade) {
        List<Member> found = new ArrayList<>();
        for (Member member : members) {
            if (member.grade().equals(grade)) {
                found.add(member);
            }
        }
        return found;  // 비어 있어도 null 이 아니라 빈 리스트
    }
}
