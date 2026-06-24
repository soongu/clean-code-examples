package cleancode.refactoring.conditional;

/**
 * 늘 함께 다니는 (개수·무게·거리)를 하나의 의미 있는 객체로 묶는다(매개변수 객체).
 * A-2에서 본 'PostForm 으로 인자를 묶기'가, 데이터 뭉치 냄새를 없애는 리팩토링 기법으로 돌아온 자리다.
 */
public record Shipment(int itemCount, int weightGram, int distanceKm) {
}
