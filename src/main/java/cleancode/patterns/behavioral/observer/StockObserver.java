package cleancode.patterns.behavioral.observer;

/**
 * 옵저버(구독자)의 약속 — "재입고가 일어났다"는 통지를 받는 한 가지.
 *
 * 이메일 알리미든 배지 갱신기든 로그 기록기든, 통지를 받고 싶은 쪽은 이 약속만 구현한다.
 * 발행자는 이 약속에만 대고 알릴 뿐, 구독자가 통지를 받아 무엇을 하는지는 모른다.
 */
public interface StockObserver {

    void onRestock(String product, int quantity);
}
