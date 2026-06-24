package cleancode.patterns.structural.adapter;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class AdapterTest {

    @DisplayName("Before: 클라이언트가 외부 dispatch 시그니처에 직접 묶여 동작한다")
    @Test
    void beforeCallsThirdPartyDirectly() {
        ThirdPartySms sms = new ThirdPartySms();
        SmsClientBefore client = new SmsClientBefore(sms);

        client.notifyUser("010-1111-2222", "안녕하세요");

        assertEquals("010-1111-2222", sms.getLastPhoneNumber());
        assertEquals("안녕하세요", sms.getLastBody());
    }

    @DisplayName("After: 어댑터의 send 가 외부 dispatch 로 올바른 인자로 변환·위임된다")
    @Test
    void adapterTranslatesSendToDispatch() {
        ThirdPartySms sms = new ThirdPartySms();
        SmsAdapter adapter = new SmsAdapter(sms);

        adapter.send("010-1111-2222", "안녕하세요");

        assertEquals("010-1111-2222", sms.getLastPhoneNumber());
        assertEquals("안녕하세요", sms.getLastBody());
    }

    @DisplayName("클라이언트는 MessageSender 타입에만 의존해 다형적으로 동작한다")
    @Test
    void clientDependsOnlyOnMessageSender() {
        ThirdPartySms sms = new ThirdPartySms();
        MessageSender sender = new SmsAdapter(sms);

        sender.send("010-3333-4444", "주문이 접수되었습니다");

        assertEquals("010-3333-4444", sms.getLastPhoneNumber());
        assertEquals("주문이 접수되었습니다", sms.getLastBody());
    }
}
