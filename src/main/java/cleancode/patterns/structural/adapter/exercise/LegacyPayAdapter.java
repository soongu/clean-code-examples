package cleancode.patterns.structural.adapter.exercise;

/**
 * 어댑터. 외부 결제 게이트웨이를 우리 PaymentProcessor 약속 모양으로 바꿔 끼운다.
 *
 * LegacyPayGateway 를 필드로 감싸고, 우리 pay(amount) 가 들어오면 외부 requestPayment(amount) 로
 * 넘긴다(변환·위임). 외부 시그니처를 아는 곳은 이 어댑터 한 곳뿐이라, 결제사가 바뀌어도
 * 여기 안만 고치면 된다.
 */
public class LegacyPayAdapter implements PaymentProcessor {

    private final LegacyPayGateway gateway;

    public LegacyPayAdapter(LegacyPayGateway gateway) {
        this.gateway = gateway;
    }

    @Override
    public String pay(int amount) {
        return gateway.requestPayment(amount);
    }
}
