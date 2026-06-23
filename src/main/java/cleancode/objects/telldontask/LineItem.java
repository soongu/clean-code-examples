package cleancode.objects.telldontask;

/**
 * 주문 항목 — 이름, 단가, 수량을 담는 자료구조.
 */
public record LineItem(String name, int unitPrice, int quantity) {
}
