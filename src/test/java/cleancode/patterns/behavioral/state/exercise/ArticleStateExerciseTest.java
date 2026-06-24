package cleancode.patterns.behavioral.state.exercise;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class ArticleStateExerciseTest {

    @DisplayName("After: 초안 → 검토 → 발행으로 상태가 전이된다")
    @Test
    void stateTransitions() {
        Article article = new Article();
        assertEquals("DRAFT", article.status());

        article.submit();
        assertEquals("REVIEW", article.status());

        article.approve();
        assertEquals("PUBLISHED", article.status());
    }

    @DisplayName("After: 검토 중인 글을 반려하면 초안으로 돌아간다")
    @Test
    void rejectReturnsToDraft() {
        Article article = new Article();
        article.submit();

        article.reject();
        assertEquals("DRAFT", article.status());
    }

    @DisplayName("행동 보존: Before(if 중복)와 After(상태 객체)가 같은 전이·예외를 낸다")
    @Test
    void afterMatchesBefore() {
        ArticleBefore before = new ArticleBefore();
        Article after = new Article();

        before.submit();
        after.submit();
        assertEquals(before.status(), after.status());

        // 초안만 검토 요청 가능 — 검토 상태에서 submit 은 양쪽 다 예외
        assertThrows(IllegalStateException.class, before::submit);
        assertThrows(IllegalStateException.class, after::submit);
    }
}
