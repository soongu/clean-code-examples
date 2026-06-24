package cleancode.patterns.structural.adapter.exercise;

/**
 * 우리가 고칠 수 없는 외부 결제 게이트웨이(어댑티). 시그니처가 우리와 다르다.
 *
 * 우리는 pay(금액) 으로 부르고 싶은데, 이쪽은 requestPayment(원 단위 금액) 으로 부르고
 * "APPROVED-금액" 형태의 승인 문자열을 돌려준다. 우리가 이 코드를 직접 수정할 수는 없다.
 */
public class LegacyPayGateway {

    public String requestPayment(long amountInWon) {
        return "APPROVED-" + amountInWon;
    }
}
