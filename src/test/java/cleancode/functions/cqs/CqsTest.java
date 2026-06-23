package cleancode.functions.cqs;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class CqsTest {

    @DisplayName("명령과 조회를 분리해도 새 키 저장 시 '처음 저장'을 동일하게 판단한다")
    @Test
    void newKeyIsDetectedSameWay() {
        CqsBefore before = new CqsBefore();
        boolean beforeIsNew = before.set("nick", "재훈");

        CqsAfter after = new CqsAfter();
        boolean afterIsNew = !after.exists("nick");
        after.set("nick", "재훈");

        assertEquals(beforeIsNew, afterIsNew);
        assertEquals(before.get("nick"), after.get("nick"));
    }

    @DisplayName("명령과 조회를 분리해도 기존 키 덮어쓰기 시 '처음 아님'을 동일하게 판단한다")
    @Test
    void existingKeyIsDetectedSameWay() {
        CqsBefore before = new CqsBefore();
        before.set("nick", "재훈");
        boolean beforeIsNew = before.set("nick", "민지");

        CqsAfter after = new CqsAfter();
        after.set("nick", "재훈");
        boolean afterIsNew = !after.exists("nick");
        after.set("nick", "민지");

        assertEquals(beforeIsNew, afterIsNew);
        assertEquals(before.get("nick"), after.get("nick"));
    }
}
