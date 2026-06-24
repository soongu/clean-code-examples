package cleancode.refactoring.smells;

/**
 * 코드 스멜 — 데이터 뭉치(Data Clumps).
 *
 * (시작 X·Y)와 (끝 X·Y)가 늘 함께 몰려다닌다. 이 메서드에도 네 개, 저 메서드에도 같은 네 개가 한 묶음으로 따라다닌다.
 * 늘 같이 다니는 값들은 객체 하나로 묶으라는 신호다 — 매개변수 객체(Step 6에서 정면으로 다룬다).
 */
public class DataClumps {

    public double distance(int startX, int startY, int endX, int endY) {
        int dx = endX - startX;
        int dy = endY - startY;
        return Math.sqrt((double) (dx * dx + dy * dy));
    }

    public boolean isSamePoint(int startX, int startY, int endX, int endY) {
        return startX == endX && startY == endY;
    }
}
