package cleancode.objects.immutability;

import java.util.List;

/**
 * After — 불변 예약 객체.
 *
 * 생성자에서 방어적 복사(List.copyOf)로 외부 변경을 차단한다.
 * guests() 는 불변 리스트를 반환해 외부 수정이 불가능하다.
 * setter 가 없으므로 생성 이후 상태가 절대 바뀌지 않는다.
 */
public class ReservationAfter {

    private final String restaurantName;
    private final List<String> guests;

    public ReservationAfter(String restaurantName, List<String> guests) {
        this.restaurantName = restaurantName;
        this.guests = List.copyOf(guests);  // 방어적 복사 — 원본 변경 차단
    }

    public String restaurantName() {
        return restaurantName;
    }

    /** 불변 리스트를 반환한다. 호출부가 add/remove 를 시도하면 예외가 발생한다. */
    public List<String> guests() {
        return guests;
    }

    public int guestCount() {
        return guests.size();
    }
}
