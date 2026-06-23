package cleancode.solid.isp;

/**
 * [기초 과제] After — 재생만 하는 기기는 Playable 약속만 구현한다.
 *
 * 안 쓰는 record()·stream() 빈 껍데기가 사라졌다.
 */
public class MusicPlayer implements Playable {

    @Override
    public String play(String file) {
        return "[재생] " + file;
    }
}
