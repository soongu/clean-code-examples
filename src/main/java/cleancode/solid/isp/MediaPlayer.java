package cleancode.solid.isp;

/**
 * [기초 과제] Before — 재생·녹음·스트리밍을 한 인터페이스에 다 몰아넣은 뚱뚱한 인터페이스.
 *
 * 재생만 하는 기기도 이걸 구현하면 안 쓰는 record()·stream() 을 떠안는다.
 */
public interface MediaPlayer {

    String play(String file);

    String record(String file);

    String stream(String url);
}
