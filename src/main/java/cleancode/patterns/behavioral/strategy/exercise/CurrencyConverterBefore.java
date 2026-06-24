package cleancode.patterns.behavioral.strategy.exercise;

/**
 * 과제 [기초] Before — 통화가 늘 때마다 else if 를 더해야 하는 거대한 환율 변환.
 */
public class CurrencyConverterBefore {

    public long toKrw(String currency, long amount) {
        if (currency.equals("USD")) {
            return amount * 1300;
        } else if (currency.equals("EUR")) {
            return amount * 1400;
        } else if (currency.equals("JPY")) {
            return amount * 9;
        } else {
            throw new IllegalArgumentException("지원하지 않는 통화: " + currency);
        }
    }
}
