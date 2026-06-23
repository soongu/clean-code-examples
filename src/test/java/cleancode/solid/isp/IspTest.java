package cleancode.solid.isp;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class IspTest {

    @DisplayName("단순 프린터의 인쇄 동작은 Before/After 가 같다(행동 보존)")
    @Test
    void printBehaviorIsPreserved() {
        SimplePrinterBefore before = new SimplePrinterBefore();
        SimplePrinter after = new SimplePrinter();

        assertEquals(before.print("계약서"), after.print("계약서"));
    }

    @DisplayName("Before: 단순 프린터가 안 쓰는 scan() 을 강요당해 호출하면 예외가 터진다")
    @Test
    void beforeForcesUnusedMethod() {
        SimplePrinterBefore before = new SimplePrinterBefore();

        assertThrows(UnsupportedOperationException.class, before::scan);
    }

    @DisplayName("After: 역할별 인터페이스라 복합기는 세 역할을 모두 수행한다")
    @Test
    void afterMultiFunctionDoesAllRoles() {
        MultiFunctionMachine machine = new MultiFunctionMachine();

        assertEquals("[인쇄] 계약서", machine.print("계약서"));
        assertEquals("[스캔] 문서를 읽었습니다", machine.scan());
        assertEquals("[팩스] 계약서 전송", machine.fax("계약서"));
    }
}
