package cleancode.functions.small;

public class WithdrawAfter {

    private static final int WITHDRAW_COOLDOWN_DAYS = 7;

    public WithdrawResult withdraw(Member member) {
        if (isEligibleToWithdraw(member)) {
            return new WithdrawResult(true, farewellMessage(member));
        }
        return new WithdrawResult(false, member.name() + "님은 아직 탈퇴할 수 없습니다.");
    }

    private boolean isEligibleToWithdraw(Member member) {
        boolean passedCooldown = member.daysSinceJoined() >= WITHDRAW_COOLDOWN_DAYS;
        boolean notSuspended = !member.isSuspended();
        boolean hasNoPoint = member.point() == 0;
        return passedCooldown && notSuspended && hasNoPoint;
    }

    private String farewellMessage(Member member) {
        return member.name() + "님, 그동안 함께해 주셔서 감사합니다. 다시 만나요!";
    }
}
