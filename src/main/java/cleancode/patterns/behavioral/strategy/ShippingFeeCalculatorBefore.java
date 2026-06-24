package cleancode.patterns.behavioral.strategy;

/**
 * Before — 배송 방법마다 분기가 늘어나는 거대한 if/switch.
 *
 * 배송 방법이 하나 늘 때마다 이 메서드를 열어 else if 한 가지를 더 끼워 넣어야 한다.
 * "배송비를 계산한다"는 한 가지 일에 모든 방법의 계산식이 한 덩어리로 엉켜 있다.
 * 계산식 하나를 고치려 해도 이 큰 메서드 전체를 다시 읽어야 한다.
 */
public class ShippingFeeCalculatorBefore {

    public int fee(String method, int weightGram) {
        if (method.equals("STANDARD")) {
            return 3000;
        } else if (method.equals("EXPRESS")) {
            return 5000;
        } else if (method.equals("OVERNIGHT")) {
            return 9000 + (weightGram / 1000) * 1000;
        } else {
            throw new IllegalArgumentException("알 수 없는 배송 방법: " + method);
        }
    }
}
