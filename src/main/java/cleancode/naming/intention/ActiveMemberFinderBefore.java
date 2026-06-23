package cleancode.naming.intention;

import java.util.ArrayList;
import java.util.List;

public class ActiveMemberFinderBefore {

    public List<Member> f(List<Member> l) {
        List<Member> r = new ArrayList<>();
        for (Member e : l) {
            if (e.isActive()) {
                r.add(e);
            }
        }
        return r;
    }
}
