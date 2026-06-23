package cleancode.patterns.creational.builder;

/**
 * Before — 선택 항목이 많아 생성자 인자가 줄줄이 늘어난다(점층적 생성자, telescoping).
 *
 * 호출부는 new PizzaBefore(12, true, false, true, false, true) 처럼 적게 되는데,
 * 세 번째 true 가 페퍼로니인지 버섯인지 인자 순서를 외워야 알 수 있다. boolean 이 줄지어
 * 서면 한 칸만 밀려도 다른 피자가 된다. A-2 에서 "인자는 0~2개, 많아지면 객체로" 라고
 * 했던 그 신호가 정확히 여기서 켜진다.
 */
public class PizzaBefore {

    private final int size;
    private final boolean cheese;
    private final boolean pepperoni;
    private final boolean mushroom;
    private final boolean onion;
    private final boolean bacon;

    public PizzaBefore(int size, boolean cheese, boolean pepperoni,
            boolean mushroom, boolean onion, boolean bacon) {
        this.size = size;
        this.cheese = cheese;
        this.pepperoni = pepperoni;
        this.mushroom = mushroom;
        this.onion = onion;
        this.bacon = bacon;
    }

    public int size() {
        return size;
    }

    public boolean hasCheese() {
        return cheese;
    }

    public boolean hasBacon() {
        return bacon;
    }
}
