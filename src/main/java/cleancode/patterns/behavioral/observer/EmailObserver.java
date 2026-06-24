package cleancode.patterns.behavioral.observer;

/**
 * 구독자 구현 — 재입고를 통지받아 알림 문구를 만든다.
 *
 * 실제로는 메일을 보내겠지만, 여기서는 마지막 통지 내용을 필드에 남겨 동작을 확인할 수 있게 했다.
 */
public class EmailObserver implements StockObserver {

    private String lastMessage = "";

    @Override
    public void onRestock(String product, int quantity) {
        this.lastMessage = product + " 재입고 알림: " + quantity + "개";
    }

    public String getLastMessage() {
        return lastMessage;
    }
}
