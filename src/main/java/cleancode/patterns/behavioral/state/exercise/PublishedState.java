package cleancode.patterns.behavioral.state.exercise;

/**
 * 과제 [심화] After — 발행 상태. 더 넘어갈 곳이 없는 종착 상태.
 */
public class PublishedState implements ArticleState {

    @Override
    public ArticleState submit() {
        throw new IllegalStateException("초안만 검토 요청할 수 있습니다");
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
        return "PUBLISHED";
    }
}
