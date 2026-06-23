package cleancode.functions.small;

public class Member {

    private final String name;
    private final long daysSinceJoined;
    private final boolean suspended;
    private final int point;

    public Member(String name, long daysSinceJoined, boolean suspended, int point) {
        this.name = name;
        this.daysSinceJoined = daysSinceJoined;
        this.suspended = suspended;
        this.point = point;
    }

    public String name() {
        return name;
    }

    public long daysSinceJoined() {
        return daysSinceJoined;
    }

    public boolean isSuspended() {
        return suspended;
    }

    public int point() {
        return point;
    }
}
