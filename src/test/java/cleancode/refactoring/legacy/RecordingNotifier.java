package cleancode.refactoring.legacy;

import java.util.ArrayList;
import java.util.List;

/**
 * 테스트용 가짜 Notifier(test double). 진짜로 보내는 대신, 보낸 메시지를 기록만 한다.
 *
 * 이음새(Notifier 인터페이스)가 열려 있어 이 가짜를 코어에 끼울 수 있다. 덕분에 진짜 메일을
 * 보내지 않고도 "무엇을, 몇 번 보냈는지"를 단언으로 확인할 수 있다.
 */
class RecordingNotifier implements Notifier {

    private final List<String> sent = new ArrayList<>();

    @Override
    public void send(String message) {
        sent.add(message);
    }

    int sentCount() {
        return sent.size();
    }

    String lastMessage() {
        return sent.get(sent.size() - 1);
    }
}
