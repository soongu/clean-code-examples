package cleancode.refactoring.exercise;

/**
 * [과제 3 심화] Before — 같은 결제 수단 분기가 fee 와 label 두 곳에 복사된 type code(산탄총 수술의 조짐).
 */
public class PaymentFeeBefore {

    public int fee(String method, int amount) {
        switch (method) {
            case "CARD":
                return amount * 2 / 100;
            case "BANK":
                return 0;
            case "PHONE":
                return amount * 5 / 100;
            default:
                throw new IllegalArgumentException(method);
        }
    }

    public String label(String method) {
        switch (method) {
            case "CARD":
                return "신용카드";
            case "BANK":
                return "계좌이체";
            case "PHONE":
                return "휴대폰";
            default:
                throw new IllegalArgumentException(method);
        }
    }
}
