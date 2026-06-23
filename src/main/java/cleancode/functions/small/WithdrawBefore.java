package cleancode.functions.small;

public class WithdrawBefore {

    public WithdrawResult withdraw(Member member) {
        if (member.daysSinceJoined() >= 7 && !member.isSuspended() && member.point() == 0) {
            return new WithdrawResult(true,
                    member.name() + "님, 그동안 함께해 주셔서 감사합니다. 다시 만나요!");
        }
        return new WithdrawResult(false, member.name() + "님은 아직 탈퇴할 수 없습니다.");
    }
}
