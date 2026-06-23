package cleancode.solid.isp;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class MediaPlayerExerciseTest {

    @DisplayName("기초 과제 — 재생 동작은 Before(BasicPlayer)/After(MusicPlayer) 가 같다")
    @Test
    void playBehaviorIsPreserved() {
        assertEquals(new BasicPlayer().play("song.mp3"), new MusicPlayer().play("song.mp3"));
    }

    @DisplayName("기초 과제 — Before: 재생만 하는데 안 쓰는 record() 를 강요당해 예외가 터진다")
    @Test
    void beforeForcesUnusedRecord() {
        BasicPlayer before = new BasicPlayer();

        assertThrows(UnsupportedOperationException.class, () -> before.record("memo.wav"));
    }

    @DisplayName("기초 과제 — After: 재생만 하는 기기는 Playable 만 구현한다")
    @Test
    void afterSimplePlayerOnlyPlays() {
        MusicPlayer player = new MusicPlayer();

        assertEquals("[재생] song.mp3", player.play("song.mp3"));
    }

    @DisplayName("기초 과제 — After: 세 기능을 다 하는 기기만 세 역할을 함께 수행한다")
    @Test
    void afterStationDoesAllRoles() {
        MediaStation station = new MediaStation();

        assertEquals("[재생] song.mp3", station.play("song.mp3"));
        assertEquals("[녹음] memo.wav", station.record("memo.wav"));
        assertEquals("[스트리밍] http://live", station.stream("http://live"));
    }
}
