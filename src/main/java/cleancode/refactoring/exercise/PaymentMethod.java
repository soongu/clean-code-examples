package cleancode.refactoring.exercise;

/**
 * [과제 3 심화] After — 결제 수단이 자기 수수료와 이름을 안다.
 * fee 와 label 의 흩어진 switch 가 사라지고, 새 수단(예: POINT)은 상수 하나만 추가하면 된다.
 */
public enum PaymentMethod {

    CARD("신용카드") {
        @Override
        public int fee(int amount) {
            return amount * 2 / 100;
        }
    },
    BANK("계좌이체") {
        @Override
        public int fee(int amount) {
            return 0;
        }
    },
    PHONE("휴대폰") {
        @Override
        public int fee(int amount) {
            return amount * 5 / 100;
        }
    };

    private final String label;

    PaymentMethod(String label) {
        this.label = label;
    }

    public String label() {
        return label;
    }

    public abstract int fee(int amount);
}
