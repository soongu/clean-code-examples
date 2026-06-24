package cleancode.patterns.behavioral.observer;

/**
 * 구독자 구현 — 재입고가 일어난 횟수를 세어 "NEW" 배지 표시에 쓴다.
 *
 * 같은 통지를 EmailObserver 와는 전혀 다른 방식으로 처리한다. 발행자는 이 차이를 모른다.
 */
public class BadgeObserver implements StockObserver {

    private int restockCount;

    @Override
    public void onRestock(String product, int quantity) {
        this.restockCount++;
    }

    public int getRestockCount() {
        return restockCount;
    }
}
