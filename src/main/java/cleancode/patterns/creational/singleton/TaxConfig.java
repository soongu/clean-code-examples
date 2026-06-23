package cleancode.patterns.creational.singleton;

/**
 * [심화 과제] 세율을 들고 있는 전역 싱글톤. 안티패턴 풀이의 출발점이다.
 */
public class TaxConfig {

    private static TaxConfig instance;

    private int rate;

    private TaxConfig() {
    }

    public static TaxConfig getInstance() {
        if (instance == null) {
            instance = new TaxConfig();
        }
        return instance;
    }

    public int getRate() {
        return rate;
    }

    public void setRate(int rate) {
        this.rate = rate;
    }
}
