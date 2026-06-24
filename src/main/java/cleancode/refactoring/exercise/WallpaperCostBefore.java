package cleancode.refactoring.exercise;

/**
 * [과제 2 응용] Before — (width, height, pricePerArea)가 두 메서드에 한 묶음으로 따라다닌다.
 */
public class WallpaperCostBefore {

    public int wallpaperCost(int width, int height, int pricePerArea) {
        return width * height * pricePerArea;
    }

    public int wallpaperCostWithMargin(int width, int height, int pricePerArea) {
        int base = width * height * pricePerArea;
        return base + base * 10 / 100;
    }
}
