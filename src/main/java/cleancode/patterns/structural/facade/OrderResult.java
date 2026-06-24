package cleancode.patterns.structural.facade;

/**
 * 주문이 끝난 뒤 호출부가 받는 결과 — 결제 ID 와 송장 번호를 한 묶음으로 돌려준다.
 */
public record OrderResult(String paymentId, String trackingNumber) {
}
