package cleancode.refactoring.conditional;

/**
 * After — 흩어진 세 인자 대신 Shipment 하나를 받는다.
 *
 * 호출부도 'shipment 하나'로 깔끔해지고, 항목이 늘어도(예: 보험 가입 여부) Shipment 만 넓히면 된다.
 */
public class ShipmentCost {

    public int cost(Shipment shipment) {
        return shipment.itemCount() * 500
            + shipment.weightGram() / 1000 * 300
            + shipment.distanceKm() * 100;
    }
}
