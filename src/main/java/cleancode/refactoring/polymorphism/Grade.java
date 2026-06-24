package cleancode.refactoring.polymorphism;

/**
 * After — 등급마다 분기하는 대신, 등급 자체가 자기 할인율을 안다(다형성으로 조건문 교체).
 *
 * C-3의 전략·상태가 'if 를 객체로' 바꾼 것이었다면, 등급처럼 값이 닫혀 있는 집합은 enum 에 행동을 실어
 * 같은 다형성을 더 간결하게 얻는다. discount 를 부르는 쪽은 더 이상 어떤 등급인지 묻지 않는다.
 */
public enum Grade {

    REGULAR {
        @Override
        public int discount(int amount) {
            return 0;
        }
    },
    VIP {
        @Override
        public int discount(int amount) {
            return amount * 10 / 100;
        }
    },
    VVIP {
        @Override
        public int discount(int amount) {
            return amount * 20 / 100;
        }
    };

    public abstract int discount(int amount);
}
