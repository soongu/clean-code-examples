package cleancode.boundary.learningtest;

import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

/**
 * 학습 테스트 — List.of 로 만든 리스트의 불변 동작을 핀으로 박는다.
 *
 * "수정하면 어떻게 되지?" 를 문서 추측 대신 테스트로 못 박는다.
 */
class ImmutableListLearningTest {

    @DisplayName("List.of 로 만든 리스트에 add 하면 UnsupportedOperationException 이 난다")
    @Test
    void addToImmutableListThrows() {
        List<String> list = List.of("a", "b");
        assertThrows(UnsupportedOperationException.class, () -> list.add("c"));
    }

    @DisplayName("List.of 리스트는 remove 도 막힌다")
    @Test
    void removeFromImmutableListThrows() {
        List<String> list = List.of("a", "b");
        assertThrows(UnsupportedOperationException.class, () -> list.remove(0));
    }
}
