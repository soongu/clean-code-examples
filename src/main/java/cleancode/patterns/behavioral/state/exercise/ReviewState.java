package cleancode.patterns.behavioral.state.exercise;

/**
 * 과제 [심화] After — 검토 상태. 승인(발행)이나 반려(초안 복귀)가 가능하다.
 */
public class ReviewState implements ArticleState {

    @Override
    public ArticleState submit() {
        throw new IllegalStateException("초안만 검토 요청할 수 있습니다");
    }

    @Override
    public ArticleState approve() {
        return new PublishedState();
    }

    @Override
    public ArticleState reject() {
        return new DraftState();
    }

    @Override
    public String name() {
        return "REVIEW";
    }
}
