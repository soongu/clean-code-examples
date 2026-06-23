package cleancode.solid.srp;

import java.util.List;

/**
 * After — 책임 하나: 매출 집계.
 *
 * 바뀔 이유는 "집계 규칙이 바뀔 때" 하나뿐. (회계팀만 이 클래스를 건드린다)
 */
public class SalesCalculator {

    public int total(List<Integer> amounts) {
        int total = 0;
        for (int amount : amounts) {
            total += amount;
        }
        return total;
    }
}
