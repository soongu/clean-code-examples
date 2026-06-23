package cleancode.objects.immutability;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class ReservationTest {

    @DisplayName("같은 입력에 대해 Before 와 After 의 인원 수가 같다")
    @Test
    void guestCountIsConsistentBetweenBeforeAndAfter() {
        List<String> guests = new ArrayList<>(List.of("김재훈", "박지수", "이민준"));

        ReservationBefore before = new ReservationBefore("한우마을", guests);
        ReservationAfter after = new ReservationAfter("한우마을", guests);

        assertEquals(before.guestCount(), after.guestCount());
        assertEquals(before.getGuests().get(0), after.guests().get(0));
    }

    @DisplayName("After: 생성자에 넘긴 원본 리스트를 수정해도 Reservation 내부는 바뀌지 않는다")
    @Test
    void mutatingOriginalListDoesNotAffectAfter() {
        List<String> original = new ArrayList<>(List.of("김재훈", "박지수"));
        ReservationAfter reservation = new ReservationAfter("스시집", original);

        original.add("이민준");  // 원본을 변경

        assertEquals(2, reservation.guestCount());  // 내부는 여전히 2명
    }

    @DisplayName("After: guests() 로 반환된 리스트는 수정할 수 없다")
    @Test
    void returnedGuestListIsUnmodifiable() {
        ReservationAfter reservation = new ReservationAfter("피자집", List.of("김재훈"));

        assertThrows(UnsupportedOperationException.class,
                () -> reservation.guests().add("박지수"));
    }
}
