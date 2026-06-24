package cleancode.refactoring.smells;

/**
 * 코드 스멜 — 큰 클래스(Large Class).
 *
 * Account 한 클래스가 신원(이름·이메일)·인증(비밀번호 해시)·알림 설정·결제 카드까지 다 들고 있다.
 * 필드들이 서로 다른 이유로 바뀐다 — 알림 설정을 고치려는데 결제 필드 옆을 지나야 한다.
 * 한 클래스가 너무 많은 일을 알고 있다는 신호(응집도가 낮다)다. 결국 책임별 작은 객체들로 쪼개야 한다.
 */
public class LargeClass {

    private String name;
    private String email;
    private String passwordHash;
    private boolean emailNotice;
    private boolean smsNotice;
    private String cardNumber;
    private int cardExpiryYear;

    public String name() {
        return name;
    }

    public void changeName(String name) {
        this.name = name;
    }

    public void setEmailNotice(boolean on) {
        this.emailNotice = on;
    }

    public boolean emailNotice() {
        return emailNotice;
    }

    public void registerCard(String cardNumber, int cardExpiryYear) {
        this.cardNumber = cardNumber;
        this.cardExpiryYear = cardExpiryYear;
    }

    public String maskedCard() {
        if (cardNumber == null) {
            return "(없음)";
        }
        return "****-" + cardNumber.substring(cardNumber.length() - 4);
    }
}
