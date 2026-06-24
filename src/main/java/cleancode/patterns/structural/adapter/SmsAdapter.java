package cleancode.patterns.structural.adapter;

/**
 * After — 어댑터. 외부 SMS 를 우리 MessageSender 약속 모양으로 바꿔 끼운다.
 *
 * ThirdPartySms 를 필드로 감싸고, 우리 send(to, text) 가 들어오면 외부 dispatch(to, text) 로
 * 넘긴다(변환·위임). 외부 시그니처를 아는 곳은 이제 이 어댑터 한 곳뿐이다. 클라이언트는
 * MessageSender 만 보고, 외부 라이브러리가 바뀌어도 어댑터 안만 고치면 된다.
 * A-4 에서 본 "외부 라이브러리를 경계에서 감싼다"를 패턴으로 정식화한 모습이다.
 */
public class SmsAdapter implements MessageSender {

    private final ThirdPartySms sms;

    public SmsAdapter(ThirdPartySms sms) {
        this.sms = sms;
    }

    @Override
    public void send(String to, String text) {
        sms.dispatch(to, text);
    }
}
