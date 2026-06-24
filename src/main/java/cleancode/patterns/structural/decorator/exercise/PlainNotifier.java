package cleancode.patterns.structural.decorator.exercise;

/**
 * 구체 컴포넌트 — 아무 태그도 붙이지 않은 기본 알림. 데코레이터가 감쌀 가장 안쪽 알맹이다.
 */
public class PlainNotifier implements Notifier {

    @Override
    public String notify(String msg) {
        return "[알림] " + msg;
    }
}
