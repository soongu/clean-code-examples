package cleancode.refactoring.conditional;

/**
 * Before — (개수·무게·거리)라는 데이터 뭉치가 인자 세 개로 함께 몰려다닌다.
 *
 * 이 세 값은 다른 메서드에도 늘 같이 따라다닌다. 하나가 빠지거나 순서가 바뀌면 호출부가 조용히 어긋난다.
 */
public class ShipmentCostBefore {

    public int cost(int itemCount, int weightGram, int distanceKm) {
        return itemCount * 500 + weightGram / 1000 * 300 + distanceKm * 100;
    }
}
