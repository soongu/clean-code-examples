package cleancode.patterns.structural.proxy;

/**
 * After — 대리인(프록시). 파일 이름만 들고 있다가, 정말 화면에 표시할 때 진짜 이미지를 만든다.
 *
 * 생성만으로는 디스크 로딩이 일어나지 않는다(지연 로딩). display() 가 처음 불릴 때 한 번
 * RealImage 를 만들고, 그 뒤로는 만들어 둔 것을 재사용한다 — 그래서 두 번째 display 에는
 * 추가 로딩이 없다. "접근을 가로채 무거운 작업의 시점을 제어"하는 것이 프록시의 일이다.
 */
public class ProxyImage implements Image {

    private final String filename;
    private RealImage realImage;

    public ProxyImage(String filename) {
        this.filename = filename;
    }

    @Override
    public String display() {
        if (realImage == null) {
            realImage = new RealImage(filename);
        }
        return realImage.display();
    }
}
