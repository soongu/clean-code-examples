package cleancode.solid.lsp;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class BirdExerciseTest {

    @DisplayName("[심화 과제 Before] Bird 를 기대하는 자리에 Penguin 을 넣으면 약속이 깨진다")
    @Test
    void penguinBreaksBirdContract() {
        Bird bird = new Bird();
        Bird penguin = new Penguin();

        assertEquals(100, bird.fly());
        assertThrows(UnsupportedOperationException.class, penguin::fly);
    }

    @DisplayName("[심화 과제 After] 나는 새만 Flyable, 펭귄은 자기 능력(수영)만 가진다")
    @Test
    void afterSeparatesFlyingAbility() {
        Flyable sparrow = new Sparrow();
        SwimmingPenguin penguin = new SwimmingPenguin();

        assertEquals(100, sparrow.fly());
        assertEquals(50, penguin.swim());
    }
}
