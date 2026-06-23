package cleancode.patterns.creational.factorymethod;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class ButtonFactoryExerciseTest {

    @DisplayName("[기초] Before/After 가 같은 버튼을 그린다 — 행동 보존")
    @Test
    void beforeAndAfterDrawSame() {
        ButtonRendererBefore before = new ButtonRendererBefore();
        ButtonRendererAfter after = new ButtonRendererAfter(new ButtonFactory());

        assertEquals(before.render("WINDOWS"), after.render("WINDOWS"));
        assertEquals(before.render("MAC"), after.render("MAC"));
        assertEquals("[윈도우 버튼]", after.render("WINDOWS"));
    }

    @DisplayName("[기초] 새 OS(리눅스)는 팩토리에만 추가됐고 렌더러는 그대로 동작한다 — OCP")
    @Test
    void newOsOnlyTouchesFactory() {
        ButtonRendererAfter after = new ButtonRendererAfter(new ButtonFactory());

        assertEquals("[리눅스 버튼]", after.render("LINUX"));
    }
}
