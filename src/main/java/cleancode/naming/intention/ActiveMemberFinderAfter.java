package cleancode.naming.intention;

import java.util.ArrayList;
import java.util.List;

public class ActiveMemberFinderAfter {

    public List<Member> findActiveMembers(List<Member> members) {
        List<Member> activeMembers = new ArrayList<>();
        for (Member member : members) {
            if (member.isActive()) {
                activeMembers.add(member);
            }
        }
        return activeMembers;
    }
}
