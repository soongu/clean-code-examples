package cleancode.patterns.structural.facade;

/**
 * 서브시스템 ③ 배송. 상품을 주소로 보내고 송장 번호를 돌려준다.
 *
 * 마지막으로 어떤 상품을 어디로 보냈는지 기록해, 퍼사드가 결제 다음에 이 서비스를 부르는지 확인한다.
 */
public class ShippingService {

    private String lastItemId;
    private String lastAddress;

    public String ship(String itemId, String address) {
        this.lastItemId = itemId;
        this.lastAddress = address;
        return "TRACK-" + itemId;
    }

    public String getLastItemId() {
        return lastItemId;
    }

    public String getLastAddress() {
        return lastAddress;
    }
}
