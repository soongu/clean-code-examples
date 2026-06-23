package cleancode.objects.encapsulation;

/**
 * After — 의미 있는 메서드로만 잔액을 바꿀 수 있는 계좌.
 *
 * setter 를 없애고, 입금/출금이라는 행동으로만 잔액을 변경한다.
 * 출금 규칙(잔액 부족 시 거부)이 Account 안에 모여 있다.
 * balance() 조회는 정당한 접근자로 남긴다.
 */
public class AccountAfter {

    private int balance;

    public AccountAfter(int initialBalance) {
        this.balance = initialBalance;
    }

    /** 입금: 양수 금액을 잔액에 더한다. */
    public void deposit(int amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("입금액은 0보다 커야 합니다.");
        }
        this.balance += amount;
    }

    /**
     * 출금: 잔액이 충분할 때만 차감한다.
     *
     * @throws IllegalStateException 잔액 부족 시
     */
    public void withdraw(int amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("출금액은 0보다 커야 합니다.");
        }
        if (amount > balance) {
            throw new IllegalStateException("잔액이 부족합니다.");
        }
        this.balance -= amount;
    }

    /** 현재 잔액을 조회한다. */
    public int balance() {
        return balance;
    }
}
