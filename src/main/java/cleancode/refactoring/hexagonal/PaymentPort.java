package cleancode.refactoring.hexagonal;

/**
 * 포트(Port) — 코어가 바깥에 요구하는 약속.
 *
 * "결제를 해 달라"까지만 정하고, 그게 카드인지 계좌이체인지 토스인지는 정하지 않는다. 이 인터페이스는
 * 코어 안에 살고, 구현(어댑터)은 바깥에 산다. 그래서 의존성 화살표가 바깥 → 코어 방향으로 뒤집힌다.
 */
public interface PaymentPort {

    boolean pay(int amount);
}
