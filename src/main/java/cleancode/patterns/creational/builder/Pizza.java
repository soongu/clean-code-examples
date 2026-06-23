package cleancode.patterns.creational.builder;

/**
 * After — 빌더로 "필요한 토핑만 이름을 부르며" 단계별로 조립한다.
 *
 * Pizza.builder().size(12).cheese().bacon().build() 는 무엇을 넣는지가 한눈에 보인다.
 * 순서를 외울 필요도, 안 넣을 토핑에 false 를 줄지어 적을 필요도 없다. 기본값(size=12,
 * 토핑 없음)은 빌더가 들고 있고, 호출부는 바꿀 것만 말한다.
 *
 * 완성된 Pizza 는 final 필드만 가진 불변 객체다(A-3 의 불변성). 생성자는 private 이라
 * 빌더를 거치지 않고는 만들 수 없다.
 */
public class Pizza {

    private final int size;
    private final boolean cheese;
    private final boolean pepperoni;
    private final boolean mushroom;
    private final boolean onion;
    private final boolean bacon;

    private Pizza(Builder builder) {
        this.size = builder.size;
        this.cheese = builder.cheese;
        this.pepperoni = builder.pepperoni;
        this.mushroom = builder.mushroom;
        this.onion = builder.onion;
        this.bacon = builder.bacon;
    }

    public static Builder builder() {
        return new Builder();
    }

    public int size() {
        return size;
    }

    public boolean hasCheese() {
        return cheese;
    }

    public boolean hasMushroom() {
        return mushroom;
    }

    public boolean hasBacon() {
        return bacon;
    }

    public static class Builder {

        private int size = 12;
        private boolean cheese;
        private boolean pepperoni;
        private boolean mushroom;
        private boolean onion;
        private boolean bacon;

        public Builder size(int size) {
            this.size = size;
            return this;
        }

        public Builder cheese() {
            this.cheese = true;
            return this;
        }

        public Builder pepperoni() {
            this.pepperoni = true;
            return this;
        }

        public Builder mushroom() {
            this.mushroom = true;
            return this;
        }

        public Builder onion() {
            this.onion = true;
            return this;
        }

        public Builder bacon() {
            this.bacon = true;
            return this;
        }

        public Pizza build() {
            return new Pizza(this);
        }
    }
}
