package cleancode.refactoring.tradeoff;

/**
 * 가독성을 우선한 모습 — 의도가 또렷하다.
 *
 * "짝수의 제곱을 더한다"가 메서드 이름과 작은 도우미로 그대로 읽힌다. 대부분의 코드에서는 이게 옳다.
 */
public class ReadableSum {

    public long sumOfEvenSquares(int[] numbers) {
        long total = 0;
        for (int n : numbers) {
            if (isEven(n)) {
                total += square(n);
            }
        }
        return total;
    }

    private boolean isEven(int n) {
        return n % 2 == 0;
    }

    private long square(int n) {
        return (long) n * n;
    }
}
