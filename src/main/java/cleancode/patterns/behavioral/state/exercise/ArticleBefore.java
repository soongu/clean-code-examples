package cleancode.patterns.behavioral.state.exercise;

/**
 * 과제 [심화] Before — 글 상태를 문자열로 들고, 메서드마다 같은 상태 분기를 되풀이한다.
 */
public class ArticleBefore {

    private String status = "DRAFT";

    public void submit() {   // 검토 요청
        if (status.equals("DRAFT")) {
            status = "REVIEW";
        } else {
            throw new IllegalStateException("초안만 검토 요청할 수 있습니다");
        }
    }

    public void approve() {  // 승인 → 발행
        if (status.equals("REVIEW")) {
            status = "PUBLISHED";
        } else {
            throw new IllegalStateException("검토 중인 글만 발행할 수 있습니다");
        }
    }

    public void reject() {   // 반려 → 초안
        if (status.equals("REVIEW")) {
            status = "DRAFT";
        } else {
            throw new IllegalStateException("검토 중인 글만 반려할 수 있습니다");
        }
    }

    public String status() {
        return status;
    }
}
