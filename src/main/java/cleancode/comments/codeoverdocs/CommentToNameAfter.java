package cleancode.comments.codeoverdocs;

public class CommentToNameAfter {

    private static final int WITHDRAW_COOLDOWN_DAYS = 7;

    public boolean canWithdraw(Member member) {
        boolean passedCooldown = member.daysSinceJoined() >= WITHDRAW_COOLDOWN_DAYS;
        boolean notSuspended = !member.isSuspended();
        boolean hasNoPoint = member.point() == 0;

        return passedCooldown && notSuspended && hasNoPoint;
    }
}
