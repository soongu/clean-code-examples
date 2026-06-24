package cleancode.patterns.behavioral.strategy;

/**
 * 전략(Strategy) — 갈아 끼울 수 있는 알고리즘 한 가지의 약속.
 *
 * "배송비를 어떻게 계산하느냐"만 담는다. 방법마다 이 약속을 구현한 전략 객체가 따로 있고,
 * 호출부는 어떤 전략이 들어왔는지 모른 채 fee 만 부른다. 그래서 알고리즘을 통째로 갈아 끼울 수 있다.
 * 메서드가 하나뿐이라 "함수형 인터페이스"이기도 하다 — 람다 한 줄로도 표현된다.
 */
public interface ShippingFeePolicy {

    int fee(int weightGram);
}
