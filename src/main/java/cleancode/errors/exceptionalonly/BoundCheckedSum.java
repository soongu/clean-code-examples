package cleancode.errors.exceptionalonly;

/**
 * After — 경계를 정상적으로 검사해 도는 합산기.
 *
 * 배열의 길이를 for 문 조건으로 두어, 끝까지 정상적으로 순회한다.
 * 예외는 진짜 예외 상황에만 남겨 둔다. 의도가 코드에 그대로 드러난다.
 */
public class BoundCheckedSum {

    public int sum(int[] numbers) {
        int total = 0;
        for (int i = 0; i < numbers.length; i++) {
            total += numbers[i];
        }
        return total;
    }
}
