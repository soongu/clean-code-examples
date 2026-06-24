package cleancode.refactoring.exercise;

import java.util.ArrayList;
import java.util.List;

/**
 * [응용] 테스트용 가짜 알림 어댑터. 외부 푸시 없이 보낸 알림을 기록만 한다.
 */
class FakeAlertAdapter implements AlertPort {

    private final List<String> alerts = new ArrayList<>();

    @Override
    public void alert(String message) {
        alerts.add(message);
    }

    int count() {
        return alerts.size();
    }
}
