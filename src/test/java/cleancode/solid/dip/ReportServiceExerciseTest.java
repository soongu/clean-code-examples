package cleancode.solid.dip;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class ReportServiceExerciseTest {

    @DisplayName("응용 과제 — 콘솔 출력 동작이 Before/After 가 같다(행동 보존)")
    @Test
    void consoleOutputIsPreserved() {
        ReportServiceBefore before = new ReportServiceBefore();
        ReportServiceAfter after = new ReportServiceAfter(new ConsoleOutput());

        assertEquals(before.report("매출 보고"), after.report("매출 보고"));
    }

    @DisplayName("응용 과제 — After 는 코드 수정 없이 파일 출력으로 갈아 끼울 수 있다")
    @Test
    void afterCanSwapToFileWithoutCodeChange() {
        ReportServiceAfter after = new ReportServiceAfter(new FileOutput());

        assertEquals("[파일] 매출 보고", after.report("매출 보고"));
    }
}
