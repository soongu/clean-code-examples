package cleancode.refactoring.strangler;

/**
 * 배송 한 건. 무게(g)와 국내/국제 여부만 담는다.
 */
public record Parcel(int weightGrams, boolean domestic) {
}
