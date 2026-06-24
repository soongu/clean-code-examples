package cleancode.patterns.behavioral.observer;

import java.util.ArrayList;
import java.util.List;

/**
 * After — 발행자(Subject). 재고가 차면 구독자들에게 "알린다"는 사실만 안다.
 *
 * 누가 구독하는지, 그들이 통지를 받아 무엇을 하는지(이메일·배지·로그)는 모른다. 구독자 목록에
 * 대고 onRestock 만 호출할 뿐이다 — 이게 느슨한 결합이다. 새 구독자가 생겨도 subscribe 로
 * 끼워 넣으면 그만이라, 이 클래스는 한 줄도 바뀌지 않는다.
 */
public class Product {

    private final String name;
    private final List<StockObserver> observers = new ArrayList<>();
    private int stock;

    public Product(String name) {
        this.name = name;
    }

    public void subscribe(StockObserver observer) {
        observers.add(observer);
    }

    public void restock(int quantity) {
        this.stock += quantity;
        for (StockObserver observer : observers) {
            observer.onRestock(name, quantity);
        }
    }

    public int getStock() {
        return stock;
    }
}
