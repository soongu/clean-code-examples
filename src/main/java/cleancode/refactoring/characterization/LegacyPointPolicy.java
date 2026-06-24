package cleancode.refactoring.characterization;

/**
 * 리팩토링 대상이 될 '테스트 없는 레거시' 한 토막.
 *
 * 누가 언제 짰는지 모르고, 주석도 없고, 테스트도 없다. 그런데 운영 중이라 함부로 손대지 못한다.
 * 이 코드를 고치기 전에 먼저 '지금 무엇을 하는지'를 테스트로 박제한다(특성화 테스트).
 * 규칙이 옳은지 그른지는 따지지 않는다 — 오직 '현재 동작'을 그물로 떠서 고정한다.
 */
public class LegacyPointPolicy {

    public int earn(int amount, String grade, boolean firstPurchase) {
        int point = amount / 100;
        if (grade != null && grade.equals("VIP")) {
            point = point * 2;
        } else if (grade != null && grade.equals("VVIP")) {
            point = point * 3;
        }
        if (firstPurchase) {
            point = point + 1000;
        }
        if (point > 50000) {
            point = 50000;
        }
        return point;
    }
}
