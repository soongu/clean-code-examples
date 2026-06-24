package cleancode.patterns.structural.decorator.exercise;

/**
 * Before — "로그 + 시각 + 기본 알림" 조합을 위한 전용 클래스.
 *
 * 로그와 시각을 더했을 뿐인데 클래스가 하나 통째로 생겼다. 태그 조합이 늘 때마다 이런
 * 전용 클래스가 계속 불어난다. 데코레이터는 이 폭발을 "겹겹이 감싸기"로 없앤다.
 */
public class LoggingTimestampNotifier implements Notifier {

    @Override
    public String notify(String msg) {
        return "[로그][시각][알림] " + msg;
    }
}
