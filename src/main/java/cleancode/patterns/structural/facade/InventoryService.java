package cleancode.patterns.structural.facade;

/**
 * 서브시스템 ① 재고. 상품이 살 수 있는 상태인지 답한다.
 *
 * 여기서는 학습용으로, "OUT-" 으로 시작하는 상품만 품절로 본다(그 외엔 재고 있음).
 * 마지막으로 무엇을 확인했는지 기록해, 퍼사드가 이 서비스를 제대로 부르는지 볼 수 있게 했다.
 */
public class InventoryService {

    private String lastCheckedItem;

    public boolean inStock(String itemId) {
        this.lastCheckedItem = itemId;
        return !itemId.startsWith("OUT-");
    }

    public String getLastCheckedItem() {
        return lastCheckedItem;
    }
}
