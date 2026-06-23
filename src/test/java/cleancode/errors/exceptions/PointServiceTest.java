package cleancode.errors.exceptions;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class PointServiceTest {

    @DisplayName("유효 입력에서 Before(에러 코드)와 After(예외)의 차감 후 잔액이 같다")
    @Test
    void validWithdrawPreservesBalance() {
        MemberRepository beforeRepo = new MemberRepository();
        MemberRepository afterRepo = new MemberRepository();
        beforeRepo.save(new Member(1L, 1000));
        afterRepo.save(new Member(1L, 1000));

        ErrorCodePointService before = new ErrorCodePointService(beforeRepo);
        PointService after = new PointService(afterRepo);

        before.withdraw(1L, 300);
        after.withdraw(1L, 300);

        assertEquals(beforeRepo.findById(1L).getPoint(),
                afterRepo.findById(1L).getPoint());
    }

    @DisplayName("Before: 회원 없음은 -1, 잔액 부족은 -2 코드를 반환한다")
    @Test
    void beforeReturnsErrorCodes() {
        MemberRepository repo = new MemberRepository();
        repo.save(new Member(1L, 100));
        ErrorCodePointService before = new ErrorCodePointService(repo);

        assertEquals(ErrorCodePointService.MEMBER_NOT_FOUND, before.withdraw(99L, 50));
        assertEquals(ErrorCodePointService.INSUFFICIENT_POINT, before.withdraw(1L, 500));
    }

    @DisplayName("After: 회원이 없으면 MemberNotFoundException 을 던진다")
    @Test
    void afterThrowsWhenMemberNotFound() {
        MemberRepository repo = new MemberRepository();
        PointService after = new PointService(repo);

        assertThrows(MemberNotFoundException.class, () -> after.withdraw(99L, 50));
    }

    @DisplayName("After: 잔액이 부족하면 InsufficientPointException 을 던진다")
    @Test
    void afterThrowsWhenInsufficientPoint() {
        MemberRepository repo = new MemberRepository();
        repo.save(new Member(1L, 100));
        PointService after = new PointService(repo);

        assertThrows(InsufficientPointException.class, () -> after.withdraw(1L, 500));
    }

    @DisplayName("호출부 비교: Before 는 if-else 분기, After 는 정상 흐름만 적어도 같은 결과")
    @Test
    void clientsProduceSameSuccessMessage() {
        MemberRepository beforeRepo = new MemberRepository();
        MemberRepository afterRepo = new MemberRepository();
        beforeRepo.save(new Member(1L, 1000));
        afterRepo.save(new Member(1L, 1000));

        ErrorCodePointClient beforeClient =
                new ErrorCodePointClient(new ErrorCodePointService(beforeRepo));
        PointClient afterClient = new PointClient(new PointService(afterRepo));

        assertEquals(beforeClient.pay(1L, 300), afterClient.pay(1L, 300));
    }
}
