package cleancode.refactoring.smells;

/**
 * 코드 스멜 — 중복 코드(Duplicated Code).
 *
 * 부가세를 더하는 같은 식(가격 * 1.1, 원 단위 반올림)이 세 메서드에 그대로 복사돼 있다.
 * 부가세율이 10%에서 바뀌는 순간 세 곳을 똑같이 고쳐야 하고, 한 곳만 빠뜨리면 버그가 된다.
 * 지금 당장은 동작이 멀쩡하다 — 그래서 '버그'가 아니라 '냄새'다. 고칠지 말지는 우리가 판단한다.
 */
public class DuplicatedCode {

    public long priceWithVat(long price) {
        return Math.round(price * 1.1);
    }

    public long shippingWithVat(long shipping) {
        return Math.round(shipping * 1.1);
    }

    public long giftWrapWithVat(long giftWrap) {
        return Math.round(giftWrap * 1.1);
    }
}
