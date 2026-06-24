package cleancode.refactoring.hexagonal;

/**
 * 어댑터(Adapter) — 포트를 실제로 구현하는 바깥쪽 부품.
 *
 * 이건 테스트용 가짜 어댑터다. 승인/거절을 미리 정해 두고, 코어가 얼마를 결제하려 했는지 기록한다.
 * 운영에서는 이 자리에 진짜 결제 게이트웨이 어댑터가 들어간다 — 코어는 그 차이를 모른다.
 * 포트가 같은 모양이라 가짜와 진짜를 자유롭게 갈아 끼울 수 있는 것, 그게 포트 & 어댑터의 핵심이다.
 */
public class FakePaymentAdapter implements PaymentPort {

    private final boolean approve;
    private int paidAmount = -1;

    public FakePaymentAdapter(boolean approve) {
        this.approve = approve;
    }

    @Override
    public boolean pay(int amount) {
        this.paidAmount = amount;
        return approve;
    }

    public int paidAmount() {
        return paidAmount;
    }
}
