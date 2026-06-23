package cleancode.solid.isp;

/**
 * [기초 과제] After — 세 기능을 다 하는 기기만 세 역할을 함께 구현한다.
 */
public class MediaStation implements Playable, Recordable, Streamable {

    @Override
    public String play(String file) {
        return "[재생] " + file;
    }

    @Override
    public String record(String file) {
        return "[녹음] " + file;
    }

    @Override
    public String stream(String url) {
        return "[스트리밍] " + url;
    }
}
