package cleancode.patterns.structural.proxy;

/**
 * 진짜 이미지. 만들어지는 순간 "디스크에서 로딩"이라는 무거운 작업을 한다(여기서는 시뮬레이션).
 *
 * 로딩이 몇 번 일어났는지 정적 카운터로 센다. 프록시가 로딩을 실제로 미루는지(지연),
 * 그리고 한 번만 로딩하는지를 테스트에서 이 카운터로 관찰한다.
 */
public class RealImage implements Image {

    private static int loadCount = 0;

    private final String filename;

    public RealImage(String filename) {
        this.filename = filename;
        loadFromDisk();
    }

    private void loadFromDisk() {
        loadCount++;
    }

    @Override
    public String display() {
        return "표시: " + filename;
    }

    public static int getLoadCount() {
        return loadCount;
    }

    public static void resetLoadCount() {
        loadCount = 0;
    }
}
