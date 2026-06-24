package cleancode.patterns.behavioral.strategy.exercise;

/**
 * 과제 [기초] After — 유로 환율 전략.
 */
public class EurExchange implements ExchangePolicy {

    @Override
    public long toKrw(long amount) {
        return amount * 1400;
    }
}
