package cleancode.naming.encoding;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class HungarianTest {

    @Test
    @DisplayName("타입 접두사를 걷어내도 라벨 생성 결과는 동일하다")
    void removingTypePrefixPreservesBehavior() {
        List<String> tags = List.of("개발", "일상", "여행");

        List<String> before = new HungarianBefore().buildLabels(tags);
        List<String> after = new HungarianAfter().buildLabels(tags);

        assertEquals(before, after);
        assertEquals(List.of("#개발", "#일상", "#여행"), after);
    }
}
