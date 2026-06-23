package cleancode.objects.encapsulation;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class AccountTest {

    @DisplayName("입금 후 출금 시 Before(setter 조작)와 After(메서드) 의 최종 잔액이 같다")
    @Test
    void depositAndWithdrawPreservesBalance() {
        AccountBefore before = new AccountBefore(0);
        AccountAfter after = new AccountAfter(0);

        // 입금 100
        before.setBalance(before.getBalance() + 100);
        after.deposit(100);

        // 출금 30
        before.setBalance(before.getBalance() - 30);
        after.withdraw(30);

        assertEquals(before.getBalance(), after.balance());
    }

    @DisplayName("잔액 부족 시 출금하면 예외가 발생한다")
    @Test
    void withdrawMoreThanBalanceThrows() {
        AccountAfter account = new AccountAfter(50);
        assertThrows(IllegalStateException.class, () -> account.withdraw(100));
    }

    @DisplayName("입금 후 잔액이 정확히 증가한다")
    @Test
    void depositIncreasesBalance() {
        AccountAfter account = new AccountAfter(0);
        account.deposit(100);
        account.deposit(50);
        assertEquals(150, account.balance());
    }
}
