package cleancode.refactoring.conditional;

/**
 * Before — 조건식과 분기 본문이 한 덩어리라 '왜 이 값이 나오는지'가 안 읽힌다.
 *
 * isHoliday || isPeakSeason 이 무슨 뜻인지, baseFee * 30 / 100 이 할증인지 할인인지 매번 머리로 풀어야 한다.
 */
public class HolidayFeeBefore {

    public int fee(int baseFee, boolean isHoliday, boolean isPeakSeason) {
        if (isHoliday || isPeakSeason) {
            return baseFee + baseFee * 30 / 100;
        } else {
            return baseFee - baseFee * 5 / 100;
        }
    }
}
