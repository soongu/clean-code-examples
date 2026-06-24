package cleancode.patterns.behavioral.state.exercise;

/**
 * 과제 [심화] After — 초안 상태. 검토 요청만 가능하다.
 */
public class DraftState implements ArticleState {

    @Override
    public ArticleState submit() {
        return new ReviewState();
    }

    @Override
    public ArticleState approve() {
        throw new IllegalStateException("검토 중인 글만 발행할 수 있습니다");
    }

    @Override
    public ArticleState reject() {
        throw new IllegalStateException("검토 중인 글만 반려할 수 있습니다");
    }

    @Override
    public String name() {
        return "DRAFT";
    }
}
