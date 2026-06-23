package cleancode.comments.codeoverdocs;

public class CommentToNameBefore {

    public boolean canWithdraw(Member member) {
        // 가입한 지 7일이 지났고, 정지 상태가 아니며, 보유 포인트가 0인 회원만 탈퇴할 수 있다.
        return member.daysSinceJoined() >= 7
                && !member.isSuspended()
                && member.point() == 0;
    }
}
