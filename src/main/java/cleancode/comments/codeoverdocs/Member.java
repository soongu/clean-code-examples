package cleancode.comments.codeoverdocs;

public class Member {

    private final int daysSinceJoined;
    private final boolean suspended;
    private final int point;

    public Member(int daysSinceJoined, boolean suspended, int point) {
        this.daysSinceJoined = daysSinceJoined;
        this.suspended = suspended;
        this.point = point;
    }

    public int daysSinceJoined() {
        return daysSinceJoined;
    }

    public boolean isSuspended() {
        return suspended;
    }

    public int point() {
        return point;
    }
}
