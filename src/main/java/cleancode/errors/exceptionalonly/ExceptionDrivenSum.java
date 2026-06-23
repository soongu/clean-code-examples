package cleancode.errors.exceptionalonly;

/**
 * Before — 예외로 루프를 끝내는, 흐름 제어에 예외를 쓴 합산기.
 *
 * 배열 끝을 ArrayIndexOutOfBoundsException 으로 감지해 while 을 빠져나간다.
 * "정상적인 끝" 을 예외로 처리하니, 코드를 읽는 사람은
 * 무엇이 정상이고 무엇이 진짜 오류인지 구분하기 어렵다.
 */
public class ExceptionDrivenSum {

    public int sum(int[] numbers) {
        int total = 0;
        int i = 0;
        try {
            while (true) {
                total += numbers[i];
                i++;
            }
        } catch (ArrayIndexOutOfBoundsException e) {
            // 배열 끝에 닿으면 예외로 루프 종료 — 정상 흐름을 예외로 다룬다
        }
        return total;
    }
}
