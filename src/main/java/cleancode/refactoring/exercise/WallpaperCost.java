package cleancode.refactoring.exercise;

/**
 * [과제 2 응용] After — 흩어진 세 인자 대신 Wall 하나를 받는다.
 * costWithMargin 은 cost 를 재사용해 중복까지 없앴다.
 */
public class WallpaperCost {

    public int cost(Wall wall) {
        return wall.width() * wall.height() * wall.pricePerArea();
    }

    public int costWithMargin(Wall wall) {
        int base = cost(wall);
        return base + base * 10 / 100;
    }
}
