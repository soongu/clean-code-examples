package cleancode.patterns.behavioral.state.exercise;

/**
 * 과제 [심화] After — 현재 상태 객체에게 동작을 위임한다. if 분기가 사라졌다.
 */
public class Article {

    private ArticleState state = new DraftState();

    public void submit() {
        state = state.submit();
    }

    public void approve() {
        state = state.approve();
    }

    public void reject() {
        state = state.reject();
    }

    public String status() {
        return state.name();
    }
}
