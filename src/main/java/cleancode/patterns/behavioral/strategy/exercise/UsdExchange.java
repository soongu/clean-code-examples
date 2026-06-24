package cleancode.patterns.behavioral.strategy.exercise;

/**
 * 과제 [기초] After — 달러 환율 전략.
 */
public class UsdExchange implements ExchangePolicy {

    @Override
    public long toKrw(long amount) {
        return amount * 1300;
    }
}
