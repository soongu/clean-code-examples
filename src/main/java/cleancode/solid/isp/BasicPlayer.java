package cleancode.solid.isp;

/**
 * [기초 과제] Before — 재생만 하는데 뚱뚱한 인터페이스를 강요당해 빈 껍데기를 채운다.
 */
public class BasicPlayer implements MediaPlayer {

    @Override
    public String play(String file) {
        return "[재생] " + file;
    }

    @Override
    public String record(String file) {
        throw new UnsupportedOperationException("녹음 미지원");
    }

    @Override
    public String stream(String url) {
        throw new UnsupportedOperationException("스트리밍 미지원");
    }
}
