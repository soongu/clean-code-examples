package cleancode.functions.flag;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class NotifierTest {

    @DisplayName("불리언 플래그를 두 메서드로 나눠도 채널별 결과는 그대로다")
    @Test
    void splittingFlagIntoTwoMethodsPreservesResult() {
        NotifierBefore before = new NotifierBefore();
        NotifierAfter after = new NotifierAfter();
        String user = "jaehoon";
        String msg = "좋아요가 눌렸어요";

        assertEquals(before.notify(user, msg, true), after.sendEmail(user, msg));
        assertEquals(before.notify(user, msg, false), after.sendSms(user, msg));
    }
}
