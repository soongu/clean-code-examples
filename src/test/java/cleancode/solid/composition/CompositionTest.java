package cleancode.solid.composition;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.HashSet;
import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class CompositionTest {

    @DisplayName("상속(Before): addAll 이 부모 내부에서 add 를 다시 불러 카운트가 6으로 이중 집계된다")
    @Test
    void inheritanceDoubleCountsBug() {
        CountingHashSet<String> set = new CountingHashSet<>();

        set.addAll(List.of("a", "b", "c"));

        assertEquals(6, set.getAddCount());
    }

    @DisplayName("컴포지션(After): 감싼 set 에 위임해 카운트가 정확히 3이다")
    @Test
    void compositionCountsCorrectly() {
        CountingSet<String> set = new CountingSet<>(new HashSet<>());

        set.addAll(List.of("a", "b", "c"));

        assertEquals(3, set.getAddCount());
        assertEquals(3, set.size());
    }
}
