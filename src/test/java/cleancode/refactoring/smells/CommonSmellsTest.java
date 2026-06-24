package cleancode.refactoring.smells;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

/**
 * Step 1 — 가장 흔한 스멜 셋(중복 코드·긴 함수·큰 클래스)이 '동작은 멀쩡하다'는 걸 못 박는다.
 * 냄새는 버그가 아니다. 그래서 테스트는 통과한다 — 고칠지 말지는 우리의 판단이다.
 */
class CommonSmellsTest {

    @DisplayName("중복 코드: 세 메서드가 같은 부가세 식을 복붙해도 값은 멀쩡히 나온다")
    @Test
    void duplicatedCode() {
        DuplicatedCode sut = new DuplicatedCode();
        assertEquals(1100, sut.priceWithVat(1000));
        assertEquals(2750, sut.shippingWithVat(2500));
        assertEquals(1099, sut.giftWrapWithVat(999));
    }

    @DisplayName("긴 함수: 합계·할인·배송비·조립을 한 메서드가 다 해도 영수증은 정확하다")
    @Test
    void longMethod() {
        LongMethod sut = new LongMethod();
        assertEquals("합계 25000원, 할인 2500원, 배송비 3000원, 최종 25500원",
            sut.checkout(new int[] {10000, 15000}, "VIP"));
        assertEquals("합계 40000원, 할인 0원, 배송비 0원, 최종 40000원",
            sut.checkout(new int[] {20000, 20000}, "REGULAR"));
    }

    @DisplayName("큰 클래스: 신원·인증·알림·결제를 한 클래스가 다 들고 있어도 각 동작은 된다")
    @Test
    void largeClass() {
        LargeClass sut = new LargeClass();
        sut.changeName("재훈");
        sut.setEmailNotice(true);
        sut.registerCard("1234567812345678", 2030);

        assertEquals("재훈", sut.name());
        assertEquals(true, sut.emailNotice());
        assertEquals("****-5678", sut.maskedCard());
    }
}
