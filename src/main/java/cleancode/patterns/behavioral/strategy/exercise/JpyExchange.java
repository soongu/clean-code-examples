package cleancode.patterns.behavioral.strategy.exercise;

/**
 * 과제 [기초] After — 엔화 환율 전략.
 */
public class JpyExchange implements ExchangePolicy {

    @Override
    public long toKrw(long amount) {
        return amount * 9;
    }
}
