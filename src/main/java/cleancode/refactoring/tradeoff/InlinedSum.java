package cleancode.refactoring.tradeoff;

/**
 * 성능 핫패스를 위해 펼쳐 둔 모습 — 결과는 ReadableSum 과 한 치도 다르지 않다.
 *
 * 도우미 메서드를 인라인으로 풀고 비트 연산을 썼다. 초당 수백만 번 도는 극한 경로라면 이런 선택이
 * 정당화될 수 있다. 하지만 그런 맥락이 아니라면, 읽기 어려워진 대가만 치를 뿐이다. 언제 이렇게 깰지를
 * 아는 게 핵심이다 — 측정 없이 '빠를 것 같아서' 펼치는 건 그냥 가독성을 버리는 것이다.
 */
public class InlinedSum {

    public long sumOfEvenSquares(int[] numbers) {
        long total = 0;
        for (int n : numbers) {
            if ((n & 1) == 0) {
                total += (long) n * n;
            }
        }
        return total;
    }
}
