package cleancode.patterns.behavioral.observer;

/**
 * Before — 발행자가 통지 대상을 직접 다 안다(강결합).
 *
 * restock 안에서 이메일 알림과 배지 갱신을 손수 호출한다. 알릴 곳이 하나 늘 때마다
 * 이 메서드를 열어 코드를 더해야 하고, "재고를 채운다"는 일과 "여기저기 알린다"는 일이
 * 한 덩어리로 엉킨다. 통지 대상이 늘수록 이 클래스가 점점 무거워진다.
 */
public class ProductBefore {

    private final StringBuilder emailLog = new StringBuilder();
    private int stock;
    private int badgeCount;

    public void restock(String name, int quantity) {
        this.stock += quantity;
        // 알려야 할 곳을 발행자가 직접 다 호출한다
        emailLog.append(name).append(" 재입고 알림: ").append(quantity).append("개");
        this.badgeCount++;
    }

    public int getStock() {
        return stock;
    }

    public String getEmailLog() {
        return emailLog.toString();
    }

    public int getBadgeCount() {
        return badgeCount;
    }
}
