package cleancode.patterns.behavioral.state.exercise;

/**
 * 과제 [심화] After — "이 상태에서 무엇을 할 수 있는가"의 약속. 각 동작은 다음 상태를 돌려준다.
 */
public interface ArticleState {

    ArticleState submit();

    ArticleState approve();

    ArticleState reject();

    String name();
}
