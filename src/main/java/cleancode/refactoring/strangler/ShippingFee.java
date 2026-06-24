package cleancode.refactoring.strangler;

/**
 * 배송비 계산 약속.
 *
 * 낡은 구현과 새 구현이 같은 약속을 구현하기 때문에, 호출하는 쪽은 어느 구현이 답했는지 모른 채
 * 똑같이 쓸 수 있다. 이 공통 약속이 있어야 '멈추지 않고 한 건씩 갈아타는' 교체가 가능하다.
 */
public interface ShippingFee {

    int calculate(Parcel parcel);
}
