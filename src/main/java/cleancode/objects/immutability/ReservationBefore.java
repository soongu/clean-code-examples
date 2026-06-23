package cleancode.objects.immutability;

import java.util.List;

/**
 * Before — 가변 예약 객체.
 *
 * setter 가 있고, getGuests() 가 내부 리스트를 그대로 반환한다.
 * 외부에서 반환된 리스트를 수정하면 Reservation 내부도 함께 바뀐다.
 */
public class ReservationBefore {

    private String restaurantName;
    private List<String> guests;

    public ReservationBefore(String restaurantName, List<String> guests) {
        this.restaurantName = restaurantName;
        this.guests = guests;           // 참조를 그대로 저장 — 위험
    }

    public String getRestaurantName() {
        return restaurantName;
    }

    public void setRestaurantName(String restaurantName) {
        this.restaurantName = restaurantName;
    }

    /** 내부 리스트를 그대로 반환 — 호출부가 마음대로 변경할 수 있다. */
    public List<String> getGuests() {
        return guests;
    }

    public void setGuests(List<String> guests) {
        this.guests = guests;
    }

    public int guestCount() {
        return guests.size();
    }
}
