package cleancode.patterns.creational.builder;

/**
 * [응용 과제] Before — 선택 항목이 많아 생성자 인자가 줄줄이 늘어선다(점층적 생성자).
 *
 * 호출: new CoffeeBefore("ESPRESSO", 2, true, false, true) — 세 boolean 의 순서를 외워야 한다.
 */
public class CoffeeBefore {

    private final String base;
    private final int shots;
    private final boolean iced;
    private final boolean decaf;
    private final boolean extraSyrup;

    public CoffeeBefore(String base, int shots, boolean iced,
            boolean decaf, boolean extraSyrup) {
        this.base = base;
        this.shots = shots;
        this.iced = iced;
        this.decaf = decaf;
        this.extraSyrup = extraSyrup;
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
}
