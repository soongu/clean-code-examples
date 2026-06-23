package cleancode.patterns.creational.builder;

/**
 * [응용 과제] After — 빌더로 넣을 것만 이름을 불러 조립한다.
 *
 * Coffee.builder().base("ESPRESSO").shots(2).iced().extraSyrup().build()
 * 기본값(샷 1, 따뜻하게, 디카페인 아님, 시럽 없음)은 빌더가 들고 있다.
 */
public class Coffee {

    private final String base;
    private final int shots;
    private final boolean iced;
    private final boolean decaf;
    private final boolean extraSyrup;

    private Coffee(Builder builder) {
        this.base = builder.base;
        this.shots = builder.shots;
        this.iced = builder.iced;
        this.decaf = builder.decaf;
        this.extraSyrup = builder.extraSyrup;
    }

    public static Builder builder() {
        return new Builder();
    }

    public String base() {
        return base;
    }

    public int shots() {
        return shots;
    }

    public boolean isIced() {
        return iced;
    }

    public boolean isDecaf() {
        return decaf;
    }

    public boolean hasExtraSyrup() {
        return extraSyrup;
    }

    public static class Builder {

        private String base = "AMERICANO";
        private int shots = 1;
        private boolean iced;
        private boolean decaf;
        private boolean extraSyrup;

        public Builder base(String base) {
            this.base = base;
            return this;
        }

        public Builder shots(int shots) {
            this.shots = shots;
            return this;
        }

        public Builder iced() {
            this.iced = true;
            return this;
        }

        public Builder decaf() {
            this.decaf = true;
            return this;
        }

        public Builder extraSyrup() {
            this.extraSyrup = true;
            return this;
        }

        public Coffee build() {
            return new Coffee(this);
        }
    }
}
