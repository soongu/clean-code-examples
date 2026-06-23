package cleancode.errors.nullreturn;

import java.util.ArrayList;
import java.util.List;

/**
 * Before — 결과가 없으면 null 을 돌려주는 조회기.
 *
 * 등급에 맞는 회원이 한 명도 없으면 빈 리스트가 아니라 null 을 반환한다.
 * 호출부가 null 검사를 깜빡하면, 바로 다음 줄에서 NullPointerException 이 터진다.
 */
public class NullReturningMemberFinder {

    private final List<Member> members;

    public NullReturningMemberFinder(List<Member> members) {
        this.members = members;
    }

    /** 등급으로 회원을 찾는다. 없으면 null 을 반환한다. */
    public List<Member> findByGrade(String grade) {
        List<Member> found = new ArrayList<>();
        for (Member member : members) {
            if (member.grade().equals(grade)) {
                found.add(member);
            }
        }
        if (found.isEmpty()) {
            return null;  // 호출부가 검사를 잊으면 NPE 의 씨앗이 된다
        }
        return found;
    }
}
