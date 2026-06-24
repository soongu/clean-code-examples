package cleancode.patterns.structural.adapter;

/**
 * Before — 클라이언트가 외부 라이브러리의 시그니처에 직접 묶여 있다.
 *
 * dispatch(...) 라는 외부 메서드 이름과 인자 순서를 호출부가 그대로 안다.
 * 외부 라이브러리를 다른 것으로 갈아끼우거나 시그니처가 바뀌면, 이 호출부도 같이 고쳐야 한다.
 * 외부의 사정이 우리 코드 한가운데로 새어 들어온 모습이다.
 */
public class SmsClientBefore {

    private final ThirdPartySms sms;

    public SmsClientBefore(ThirdPartySms sms) {
        this.sms = sms;
    }

    public void notifyUser(String to, String text) {
        sms.dispatch(to, text);
    }
}
