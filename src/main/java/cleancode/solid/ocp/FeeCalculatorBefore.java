package cleancode.solid.ocp;

/**
 * [응용 과제 Before] 결제 수단마다 if-else — 새 수단이 생기면 또 수정해야 한다(OCP 위반).
 */
public class FeeCalculatorBefore {

    public int fee(String method, int amount) {
        if (method.equals("CARD")) {
            return amount * 3 / 100;
        } else if (method.equals("BANK")) {
            return amount * 1 / 100;
        }
        return 0;
    }
}
