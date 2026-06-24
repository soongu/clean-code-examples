package cleancode.refactoring.conditional;

/**
 * After — 조건식과 각 분기를 의도가 드러나는 메서드로 분해한다(조건문 분해).
 *
 * fee 는 이제 '성수기면 할증, 아니면 할인'이라는 뜻 그대로 읽힌다. 숫자 30·5 는 메서드 이름 뒤로 숨었다.
 */
public class HolidayFee {

    public int fee(int baseFee, boolean isHoliday, boolean isPeakSeason) {
        if (isHigherSeason(isHoliday, isPeakSeason)) {
            return surcharged(baseFee);
        }
        return discounted(baseFee);
    }

    private boolean isHigherSeason(boolean isHoliday, boolean isPeakSeason) {
        return isHoliday || isPeakSeason;
    }

    private int surcharged(int baseFee) {
        return baseFee + baseFee * 30 / 100;
    }

    private int discounted(int baseFee) {
        return baseFee - baseFee * 5 / 100;
    }
}
