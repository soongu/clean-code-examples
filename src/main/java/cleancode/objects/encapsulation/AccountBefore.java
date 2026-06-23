package cleancode.objects.encapsulation;

/**
 * Before — getter/setter 로 잔액을 외부에 노출한 계좌.
 *
 * 호출부가 acc.setBalance(acc.getBalance() - amount) 처럼
 * 잔액을 꺼내서 직접 조작한다.
 * 출금 규칙(잔액 부족 시 거부 등)을 어디서든 무시할 수 있다.
 */
public class AccountBefore {

    private int balance;

    public AccountBefore(int initialBalance) {
        this.balance = initialBalance;
    }

    public int getBalance() {
        return balance;
    }

    public void setBalance(int balance) {
        this.balance = balance;
    }
}
