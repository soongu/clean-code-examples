package cleancode.patterns.structural.decorator.exercise;

/**
 * 구체 데코레이터 — 감싼 알림 결과 앞에 "[시각]" 태그를 덧붙인다.
 *
 * 로그 데코레이터와 똑같은 구조다. 자기 태그(시각)만 알고 나머지는 안쪽에 위임한다.
 */
public class TimestampDecorator extends NotifierDecorator {

    public TimestampDecorator(Notifier base) {
        super(base);
    }

    @Override
    public String notify(String msg) {
        return "[시각]" + base.notify(msg);
    }
}
