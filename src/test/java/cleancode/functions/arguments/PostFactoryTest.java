package cleancode.functions.arguments;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class PostFactoryTest {

    @DisplayName("인자 6개를 매개변수 객체 하나로 묶어도 만들어진 게시물은 동일하다")
    @Test
    void parameterObjectPreservesResult() {
        Post before = new PostFactoryBefore()
                .create("jaehoon", "제주 바다", "https://img/1.jpg", "제주", true, false);
        Post after = new PostFactoryAfter()
                .create(new PostForm("jaehoon", "제주 바다", "https://img/1.jpg", "제주", true, false));

        assertEquals(before, after);
    }
}
