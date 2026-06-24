package cleancode.patterns.behavioral.strategy.exercise;

/**
 * 과제 [기초] After — 갈아 끼울 환율 변환 전략의 약속. 메서드가 하나뿐이라 람다로도 표현된다.
 */
public interface ExchangePolicy {

    long toKrw(long amount);
}
